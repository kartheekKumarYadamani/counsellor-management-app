package org.belenits.counsellormanagementapp.service;

import org.belenits.counsellormanagementapp.dto.EnquiryDto;
import org.belenits.counsellormanagementapp.dto.FilterRequestDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EnquiryService {

    EnquiryDto submitEnquiry(Integer counsellorId, EnquiryDto enquiryDto);

    EnquiryDto getEnquiryById(Integer id);

    List<EnquiryDto> getAllEnquiries(Pageable pageable);

    EnquiryDto updateEnquiry(Integer counsellorId, Integer enqId, EnquiryDto enquiryDto);

    List<EnquiryDto> getAllEnquiries(Integer counsellorId, Pageable pageable);

    List<EnquiryDto> filter(FilterRequestDto dto, Pageable pageable);

}