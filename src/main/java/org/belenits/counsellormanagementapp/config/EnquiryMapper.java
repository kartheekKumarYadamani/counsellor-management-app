package org.belenits.counsellormanagementapp.config;

import org.belenits.counsellormanagementapp.dto.EnquiryDto;
import org.belenits.counsellormanagementapp.entity.Course;
import org.belenits.counsellormanagementapp.entity.Enquiry;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class EnquiryMapper {

    public EnquiryDto convertToDto(Enquiry enquiry){

        EnquiryDto dto=new EnquiryDto();

        dto.setEnqId(enquiry.getEnqId());
        dto.setName(enquiry.getName());
        dto.setEmail(enquiry.getEmail());
        dto.setPhoneNo(enquiry.getPhoneNo());
        dto.setStatus(enquiry.getStatus());
        dto.setCourseMode(enquiry.getCourseMode());

        if(enquiry.getCourses()!=null){
            dto.setCourseIds(enquiry.getCourses().stream().map(Course::getId).collect(Collectors.toList()));
        }

        return dto;
    }

    public Enquiry convertToEntity(EnquiryDto dto){

        Enquiry enquiry=new Enquiry();

        enquiry.setEnqId(dto.getEnqId());
        enquiry.setName(dto.getName());
        enquiry.setEmail(dto.getEmail());
        enquiry.setPhoneNo(dto.getPhoneNo());
        enquiry.setStatus(dto.getStatus());
        enquiry.setCourseMode(dto.getCourseMode());

        return enquiry;
    }

}