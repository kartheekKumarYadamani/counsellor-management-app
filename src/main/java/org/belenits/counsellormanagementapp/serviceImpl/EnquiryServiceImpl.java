package org.belenits.counsellormanagementapp.serviceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.config.EnquiryMapper;
import org.belenits.counsellormanagementapp.dto.EnquiryDto;
import org.belenits.counsellormanagementapp.dto.FilterRequestDto;
import org.belenits.counsellormanagementapp.entity.Counsellor;
import org.belenits.counsellormanagementapp.entity.Course;
import org.belenits.counsellormanagementapp.entity.Enquiry;
import org.belenits.counsellormanagementapp.entity.Status;
import org.belenits.counsellormanagementapp.exception.CounsellorNotFoundException;
import org.belenits.counsellormanagementapp.exception.EnquiryNotFoundException;
import org.belenits.counsellormanagementapp.repository.CounsellorRepository;
import org.belenits.counsellormanagementapp.repository.CourseRepository;
import org.belenits.counsellormanagementapp.repository.EnquiryRepository;
import org.belenits.counsellormanagementapp.service.CounsellorService;
import org.belenits.counsellormanagementapp.service.EnquiryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class EnquiryServiceImpl implements EnquiryService {

    private final EnquiryRepository enquiryRepository;
    private final CounsellorService counsellorService;
    private final EnquiryMapper enquiryMapper;
    private final CourseRepository courseRepository;
    private final CounsellorRepository counsellorRepository;

    @Override
    public EnquiryDto submitEnquiry(Integer counsellorId, EnquiryDto enquiryDto) {
        log.info("Creating new Enquiry for counsellor ID {}", counsellorId);

        if (counsellorId == null || counsellorId <= 0) {
            throw new CounsellorNotFoundException("Counsellor with ID " + counsellorId + " not found");
        }
        if (enquiryDto.getEmail() == null || enquiryDto.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        Counsellor counsellor = counsellorRepository.findById(counsellorId)
                .orElseThrow(() -> new CounsellorNotFoundException("Counsellor with ID " + counsellorId + " not found"));

        Enquiry enquiry = enquiryMapper.convertToEntity(enquiryDto);

        List<Course> courseEntities = new ArrayList<>();
        if (enquiryDto.getCourseIds() != null && !enquiryDto.getCourseIds().isEmpty()) {
            courseEntities = courseRepository.findAllById(enquiryDto.getCourseIds());
            if (courseEntities.isEmpty()) {
                log.warn("No courses found for IDs: {}", enquiryDto.getCourseIds());
            }
        }
        enquiry.setCourses(courseEntities);
        enquiry.setCounsellor(counsellor);

        Enquiry result = enquiryRepository.save(enquiry);
        log.info("Enquiry created with ID {}", result.getEnqId());

        return enquiryMapper.convertToDto(result);
    }

    @Override
    public EnquiryDto getEnquiryById(Integer id) {
        log.info("Fetching enquiry by ID {}", id);
        Enquiry enquiry = enquiryRepository.findById(id)
                .orElseThrow(() -> new EnquiryNotFoundException("Enquiry with ID " + id + " not found"));
        return enquiryMapper.convertToDto(enquiry);
    }

    @Override
    public List<EnquiryDto> getAllEnquiries(Pageable pageable) {
        log.info("Fetching all enquiries");
        List<Enquiry> enquiries = enquiryRepository.findAll(pageable).getContent();
        return enquiries.stream().map(enquiryMapper::convertToDto).collect(Collectors.toList());
    }

    @Override
    public List<EnquiryDto> getAllEnquiries(Integer counsellorId, Pageable pageable) {
        log.info("Fetching all enquiries for counsellor ID {}", counsellorId);
        if (counsellorId == null || counsellorId <= 0) {
            throw new IllegalArgumentException("Counsellor ID must be valid");
        }
        List<Enquiry> enquiries = enquiryRepository.findAllEnquiriesByCounsellorCounsellorId(counsellorId, pageable).getContent();
        return enquiries.stream().map(enquiryMapper::convertToDto).collect(Collectors.toList());
    }

    @Override
    public EnquiryDto updateEnquiry(Integer counsellorId, Integer enqId, EnquiryDto enquiryDto) {
        log.info("Updating enquiry of counsellor {} with ID {}", counsellorId, enqId);

        if (enqId == null || enqId <= 0) {
            throw new IllegalArgumentException("Enquiry ID cannot be null or invalid");
        }
        if (counsellorId == null || counsellorId <= 0) {
            throw new IllegalArgumentException("Counsellor ID cannot be null or invalid");
        }

        counsellorService.getCounsellorById(counsellorId);

        Enquiry existingEnq = enquiryRepository.findById(enqId)
                .orElseThrow(() -> new EnquiryNotFoundException("Enquiry with ID " + enqId + " not found"));

        existingEnq.setName(enquiryDto.getName());
        existingEnq.setEmail(enquiryDto.getEmail());
        existingEnq.setPhoneNo(enquiryDto.getPhoneNo());
        existingEnq.setStatus(enquiryDto.getStatus() != null ? enquiryDto.getStatus() : Status.OPEN);
        existingEnq.setCourseMode(enquiryDto.getCourseMode());

        if (enquiryDto.getCourseIds() != null && !enquiryDto.getCourseIds().isEmpty()) {
            List<Course> newCourses = courseRepository.findAllById(enquiryDto.getCourseIds());
            existingEnq.setCourses(newCourses);
        } else if (enquiryDto.getCourseIds() != null) {
            existingEnq.setCourses(new ArrayList<>());
        }

        Enquiry updatedEnquiry = enquiryRepository.save(existingEnq);
        log.info("Enquiry updated with ID {}", updatedEnquiry.getEnqId());

        return enquiryMapper.convertToDto(updatedEnquiry);
    }

    @Override
    public List<EnquiryDto> filter(FilterRequestDto filterDto, Pageable pageable) {
        log.info("Filtering enquiries with filter: {}", filterDto);

        List<Enquiry> enquiries;

        if (filterDto.getCounsellorId() != null) {
            enquiries = enquiryRepository.findAllEnquiriesByCounsellorCounsellorId(filterDto.getCounsellorId(),pageable).getContent();
        } else {
            enquiries = enquiryRepository.findAll(pageable).getContent();
        }

        if (filterDto.getStatus() != null) {
            enquiries = enquiries.stream()
                    .filter(e -> e.getStatus().equals(filterDto.getStatus())).collect(Collectors.toList());
        }

        if (filterDto.getCourseMode() != null) {
            enquiries = enquiries.stream()
                    .filter(e -> e.getCourseMode().equals(filterDto.getCourseMode())).collect(Collectors.toList());
        }

        if (filterDto.getCourseId() != null) {
            enquiries = enquiries.stream()
                    .filter(e -> e.getCourses() != null && e.getCourses().stream()
                            .anyMatch(c -> c.getId().equals(filterDto.getCourseId()))).collect(Collectors.toList());
        }

        return enquiries.stream().map(enquiryMapper::convertToDto).collect(Collectors.toList());
    }

}