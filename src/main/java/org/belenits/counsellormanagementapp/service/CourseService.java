package org.belenits.counsellormanagementapp.service;

import org.belenits.counsellormanagementapp.dto.CourseDto;
import org.belenits.counsellormanagementapp.entity.Course;

import java.util.List;
public interface CourseService {

    CourseDto addCourse(CourseDto dto);

    List<CourseDto> getAllCourses();

    CourseDto getCourse(Integer id);

    List<Course> getCourses(List<Integer> ids);

}