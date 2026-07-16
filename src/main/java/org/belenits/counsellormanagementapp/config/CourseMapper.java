package org.belenits.counsellormanagementapp.config;

import org.belenits.counsellormanagementapp.dto.CourseDto;
import org.belenits.counsellormanagementapp.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseDto convertToDto(Course course){

        CourseDto dto=new CourseDto();

        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setFee(course.getFee());
        dto.setDuration(course.getDuration());

        return dto;
    }

    public Course convertToEntity(CourseDto dto){

        Course course=new Course();

        course.setId(dto.getId());
        course.setName(dto.getName());
        course.setFee(dto.getFee());
        course.setDuration(dto.getDuration());

        return course;
    }

}