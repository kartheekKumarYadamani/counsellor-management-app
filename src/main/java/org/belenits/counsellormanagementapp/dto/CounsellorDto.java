package org.belenits.counsellormanagementapp.dto;

import lombok.Data;

import java.util.List;

@Data
public class CounsellorDto {

    private Integer counsellorId;

    private String name;

    private String email;

    private String password;

    private Long phoneNo;

    private List<EnquiryDto> enquiries;
}