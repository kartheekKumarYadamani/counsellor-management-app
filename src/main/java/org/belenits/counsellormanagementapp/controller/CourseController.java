package org.belenits.counsellormanagementapp.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.dto.CourseDto;
import org.belenits.counsellormanagementapp.response.ApiResponse;
import org.belenits.counsellormanagementapp.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/course")
@Slf4j
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<CourseDto>> createCourse(@RequestBody CourseDto courseDto) {
        log.info("Creating course: {}", courseDto);
        CourseDto createdCourse = courseService.addCourse(courseDto);
        ApiResponse<CourseDto> response=new ApiResponse<>();
        response.setStatus(201);
        response.setMessage("Course created successfully");
        response.setData(createdCourse);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<CourseDto>>> getAllCourses() {
        log.info("Fetching all courses");
        List<CourseDto> courses = courseService.getAllCourses();
        ApiResponse<List<CourseDto>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Courses fetched successfully");
        response.setData(courses);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{Id}")
    public ResponseEntity<ApiResponse<CourseDto>> getCourseById(@PathVariable Integer Id) {
        log.info("Fetching course with ID: {}", Id);
        CourseDto course = courseService.getCourse(Id);
        ApiResponse<CourseDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Course fetched successfully");
        response.setData(course);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
