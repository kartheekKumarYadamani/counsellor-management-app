package org.belenits.counsellormanagementapp.dto;

import lombok.Data;
import org.belenits.counsellormanagementapp.entity.CourseMode;
import org.belenits.counsellormanagementapp.entity.Status;

@Data
public class FilterRequestDto {

    private Integer counsellorId;

    private Integer courseId;

    private Status status;

    private CourseMode courseMode;

}