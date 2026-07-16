package org.belenits.counsellormanagementapp.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.dto.EnquiryDto;
import org.belenits.counsellormanagementapp.dto.FilterRequestDto;
import org.belenits.counsellormanagementapp.response.ApiResponse;
import org.belenits.counsellormanagementapp.service.EnquiryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/enquiry")
public class EnquiryController {

    private final EnquiryService enquiryService;

    @PostMapping("/{Id}")
    public ResponseEntity<ApiResponse<EnquiryDto>> submitEnquiry(@PathVariable Integer Id, @RequestBody EnquiryDto enquiryDto) {
        log.info("Submitting enquiry with ID {}: {}", Id, enquiryDto);
        EnquiryDto submittedEnquiry = enquiryService.submitEnquiry(Id, enquiryDto);
        ApiResponse<EnquiryDto> response = new ApiResponse<>();
        response.setStatus(201);
        response.setMessage("Enquiry submitted successfully");
        response.setData(submittedEnquiry);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{Id}")
    public ResponseEntity<ApiResponse<EnquiryDto>> getEnquiry(@PathVariable Integer Id) {
        log.info("Fetching enquiry with ID: {}", Id);
        EnquiryDto enquiry = enquiryService.getEnquiryById(Id);
        ApiResponse<EnquiryDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Enquiry fetched successfully");
        response.setData(enquiry);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<EnquiryDto>>> getAllEnquiries() {
        log.info("Fetching all enquiries");
        List<EnquiryDto> enquiries = enquiryService.getAllEnquiries();
        ApiResponse<List<EnquiryDto>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Enquiries fetched successfully");
        response.setData(enquiries);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/filter")
    public ResponseEntity<ApiResponse<List<EnquiryDto>>> filterEnquiries(@RequestBody FilterRequestDto filterDto) {
        log.info("Filtering enquiries with criteria: {}", filterDto);
        List<EnquiryDto> enquiries = enquiryService.filter(filterDto);
        ApiResponse<List<EnquiryDto>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Enquiries filtered successfully");
        response.setData(enquiries);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{CounsellorId}/{EnquiryId}")
    public ResponseEntity<ApiResponse<EnquiryDto>> updateEnquiry(@PathVariable Integer CounsellorId, @PathVariable Integer EnquiryId, @RequestBody EnquiryDto enquiryDto) {
        log.info("Updating enquiry of counsellor {} with ID {}: {}", CounsellorId, EnquiryId, enquiryDto);
        EnquiryDto updatedEnquiry = enquiryService.updateEnquiry(CounsellorId, EnquiryId, enquiryDto);
        ApiResponse<EnquiryDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Enquiry updated successfully");
        response.setData(updatedEnquiry);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}