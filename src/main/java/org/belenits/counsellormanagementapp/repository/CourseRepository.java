package org.belenits.counsellormanagementapp.repository;

import org.belenits.counsellormanagementapp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Integer> {
}