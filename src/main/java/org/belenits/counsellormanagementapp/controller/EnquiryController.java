package org.belenits.counsellormanagementapp.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.dto.EnquiryDto;
import org.belenits.counsellormanagementapp.dto.FilterRequestDto;
import org.belenits.counsellormanagementapp.response.ApiResponse;
import org.belenits.counsellormanagementapp.service.EnquiryService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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
    public ResponseEntity<ApiResponse<List<EnquiryDto>>> getAllEnquiries(@RequestParam (required = false,defaultValue = "1") Integer pageNo,
                                                                         @RequestParam(required = false,defaultValue = "2") Integer pageSize,
                                                                         @RequestParam(required = false,defaultValue = "enqId") String sortBy,
                                                                         @RequestParam(required = false,defaultValue = "ASC") String sortDir) {
        log.info("Fetching all enquiries");
        Sort sort=null;
        if(sortDir.equalsIgnoreCase("ASC")){
            sort=Sort.by(sortBy).ascending();
        }else{
            sort=Sort.by(sortBy).descending();
        }
        List<EnquiryDto> enquiries = enquiryService.getAllEnquiries(PageRequest.of(pageNo-1,pageSize,sort));
        ApiResponse<List<EnquiryDto>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Enquiries fetched successfully");
        response.setData(enquiries);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/counsellor/{Id}")
    public ResponseEntity<ApiResponse<List<EnquiryDto>>> getEnquiriesByCounsellor(@PathVariable Integer Id,
                                                                                  @RequestParam (required = false,defaultValue = "1") Integer pageNo,
                                                                                  @RequestParam(required = false,defaultValue = "2") Integer pageSize,
                                                                                  @RequestParam(required = false,defaultValue = "enqId") String sortBy,
                                                                                  @RequestParam(required = false,defaultValue = "ASC") String sortDir) {
        log.info("Fetching enquiries for counsellor with ID: {}", Id);
        Sort sort=null;
        if(sortDir.equalsIgnoreCase("ASC")){
            sort=Sort.by(sortBy).ascending();
        }else{
            sort=Sort.by(sortBy).descending();
        }
        List<EnquiryDto> enquiries = enquiryService.getAllEnquiries(Id, PageRequest.of(pageNo-1,pageSize,sort));
        ApiResponse<List<EnquiryDto>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Enquiries fetched successfully");
        response.setData(enquiries);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/filter")
    public ResponseEntity<ApiResponse<List<EnquiryDto>>> filterEnquiries(@RequestBody FilterRequestDto filterDto,
                                                                         @RequestParam (required = false,defaultValue = "1") Integer pageNo,
                                                                         @RequestParam(required = false,defaultValue = "2") Integer pageSize,
                                                                         @RequestParam(required = false,defaultValue = "enqId") String sortBy,
                                                                         @RequestParam(required = false,defaultValue = "ASC") String sortDir) {
        log.info("Filtering enquiries with criteria: {}", filterDto);
        Sort sort=null;
        if(sortDir.equalsIgnoreCase("ASC")){
            sort=Sort.by(sortBy).ascending();
        }else{
            sort=Sort.by(sortBy).descending();
        }
        List<EnquiryDto> enquiries = enquiryService.filter(filterDto, PageRequest.of(pageNo-1,pageSize,sort));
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