package org.belenits.counsellormanagementapp.serviceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.config.CourseMapper;
import org.belenits.counsellormanagementapp.dto.CourseDto;
import org.belenits.counsellormanagementapp.entity.Course;
import org.belenits.counsellormanagementapp.repository.CourseRepository;
import org.belenits.counsellormanagementapp.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public CourseDto addCourse(CourseDto dto) {
        log.info("Adding new course: {}", dto.getName());
        Course course = courseMapper.convertToEntity(dto);
        Course saved = courseRepository.save(course);
        return courseMapper.convertToDto(saved);
    }

    @Override
    public List<CourseDto> getAllCourses() {
        log.info("Fetching all courses");
        return courseRepository.findAll().stream()
                .map(courseMapper::convertToDto).toList();
    }

    @Override
    public CourseDto getCourse(Integer id) {
        log.info("Fetching course by ID: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with ID: " + id));
        return courseMapper.convertToDto(course);
    }

    @Override
    public List<Course> getCourses(List<Integer> ids) {
        log.info("Fetching courses for IDs: {}", ids);
        return courseRepository.findAllById(ids);
    }

}