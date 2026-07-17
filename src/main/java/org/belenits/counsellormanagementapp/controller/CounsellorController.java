package org.belenits.counsellormanagementapp.controller;

import lombok.CustomLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.dto.CounsellorDto;
import org.belenits.counsellormanagementapp.dto.LoginRequestDto;
import org.belenits.counsellormanagementapp.dto.RegisterRequestDto;
import org.belenits.counsellormanagementapp.response.ApiResponse;
import org.belenits.counsellormanagementapp.response.DashboardResponse;
import org.belenits.counsellormanagementapp.service.CounsellorService;
import org.belenits.counsellormanagementapp.service.DashboardService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/counsellor")
public class CounsellorController {

    private final CounsellorService counsellorService;
    private final DashboardService dashboardService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<CounsellorDto>> register(@RequestBody RegisterRequestDto registerRequestDto) {
        log.info("Creating counsellor: {}", registerRequestDto);
        CounsellorDto createdCounsellor = counsellorService.register(registerRequestDto);
        ApiResponse<CounsellorDto> response = new ApiResponse<>();
        response.setStatus(201);
        response.setMessage("Counsellor registered successfully");
        response.setData(createdCounsellor);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<CounsellorDto>> loginCounsellor(@RequestBody LoginRequestDto loginRequestDto) {
        log.info("Logging in counsellor with email: {}", loginRequestDto.getEmail());
        CounsellorDto loggedInCounsellor = counsellorService.login(loginRequestDto);
        ApiResponse<CounsellorDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Counsellor logged in successfully");
        response.setData(loggedInCounsellor);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<CounsellorDto>> getCounsellorByEmail(@PathVariable String email) {
        log.info("Fetching counsellor with email: {}", email);
        CounsellorDto counsellor = counsellorService.getCounsellorByEmail(email);
        ApiResponse<CounsellorDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Counsellor fetched successfully");
        response.setData(counsellor);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{Id}")
    public ResponseEntity<ApiResponse<CounsellorDto>> getCounsellor(@PathVariable Integer Id) {
        log.info("Fetching counsellor with ID: {}", Id);
        CounsellorDto counsellor = counsellorService.getCounsellorById(Id);
        ApiResponse<CounsellorDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Counsellor fetched successfully");
        response.setData(counsellor);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<CounsellorDto>>> getAllCounsellors(@RequestParam(required = false, defaultValue = "1") Integer pageNo,
                                                                              @RequestParam(required = false, defaultValue = "2") Integer pageSize,
                                                                              @RequestParam(required = false, defaultValue = "counsellorId") String sortBy,
                                                                              @RequestParam(required = false, defaultValue = "ASC") String sortDir) {
        log.info("Fetching all counsellors");
        Sort sort = null;
        if (sortDir.equalsIgnoreCase("ASC")) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }
        List<CounsellorDto> counsellors = counsellorService.getAllCounsellors(PageRequest.of(pageNo - 1, pageSize, sort));
        ApiResponse<List<CounsellorDto>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Counsellors fetched successfully");
        response.setData(counsellors);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{Id}")
    public ResponseEntity<ApiResponse<CounsellorDto>> updateCounsellor(@PathVariable Integer Id, @RequestBody CounsellorDto counsellorDto) {
        log.info("Updating counsellor with ID: {}", Id);
        CounsellorDto updatedCounsellor = counsellorService.updateCounsellor(Id, counsellorDto);
        ApiResponse<CounsellorDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Counsellor updated successfully");
        response.setData(updatedCounsellor);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/dashboard/{Id}")
    public ResponseEntity<ApiResponse<DashboardResponse>> getDashboardData(@PathVariable Integer Id) {
        log.info("Fetching dashboard data for counsellor with ID: {}", Id);
        DashboardResponse dashboardData = dashboardService.getDashboard(Id);
        ApiResponse<DashboardResponse> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Dashboard data fetched successfully");
        response.setData(dashboardData);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{counsellorId}")
    public ResponseEntity<ApiResponse<CounsellorDto>> deleteCounsellor(@PathVariable Integer counsellorId) {
        log.info("Deleting counsellor with ID: {}", counsellorId);
        CounsellorDto deletedCounsellor = counsellorService.deleteCounsellor(counsellorId);
        ApiResponse<CounsellorDto> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Counsellor deleted successfully");
        response.setData(deletedCounsellor);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
