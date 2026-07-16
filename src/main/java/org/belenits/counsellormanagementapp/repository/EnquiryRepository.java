package org.belenits.counsellormanagementapp.repository;

import org.belenits.counsellormanagementapp.entity.CourseMode;
import org.belenits.counsellormanagementapp.entity.Enquiry;
import org.belenits.counsellormanagementapp.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnquiryRepository extends JpaRepository<Enquiry,Integer> {

    List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);

    long countByCounsellorCounsellorId(Integer counsellorId);

    long countByCounsellorCounsellorIdAndStatus(Integer counsellorId,
                                                Status status);

    List<Enquiry> findByCounsellorCounsellorIdAndStatus(
            Integer counsellorId,
            Status status);

    List<Enquiry> findByCounsellorCounsellorIdAndCourseMode(
            Integer counsellorId,
            CourseMode courseMode);

    List<Enquiry> findByCounsellorCounsellorIdAndCoursesId(
            Integer counsellorId,
            Integer courseId);

    List<Enquiry> findAllEnquiriesByCounsellorCounsellorId(Integer counsellorId);
}