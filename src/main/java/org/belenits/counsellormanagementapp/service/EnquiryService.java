package org.belenits.counsellormanagementapp.service;

import org.belenits.counsellormanagementapp.dto.EnquiryDto;
import org.belenits.counsellormanagementapp.dto.FilterRequestDto;
import java.util.List;

public interface EnquiryService {

    EnquiryDto submitEnquiry(Integer counsellorId, EnquiryDto enquiryDto);

    EnquiryDto getEnquiryById(Integer id);

    List<EnquiryDto> getAllEnquiries();

    EnquiryDto updateEnquiry(Integer counsellorId, Integer enqId, EnquiryDto enquiryDto);

    List<EnquiryDto> getAllEnquiries(Integer counsellorId);

    List<EnquiryDto> filter(FilterRequestDto dto);

}