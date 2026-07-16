package org.belenits.counsellormanagementapp.dto;

import lombok.Data;
import org.belenits.counsellormanagementapp.entity.CourseMode;
import org.belenits.counsellormanagementapp.entity.Status;

import java.util.List;

@Data
public class EnquiryDto {

    private Integer enqId;

    private String name;

    private String email;

    private Long phoneNo;

    private List<Integer> courseIds;

    private Status status;

    private CourseMode courseMode;

}