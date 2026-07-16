package org.belenits.counsellormanagementapp.serviceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.entity.Status;
import org.belenits.counsellormanagementapp.repository.CounsellorRepository;
import org.belenits.counsellormanagementapp.repository.EnquiryRepository;
import org.belenits.counsellormanagementapp.response.DashboardResponse;
import org.belenits.counsellormanagementapp.service.DashboardService;
import org.springframework.stereotype.Service;

import static org.apache.logging.log4j.ThreadContext.isEmpty;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardServiceImpl implements DashboardService {

    private final EnquiryRepository enquiryRepo;
    private final CounsellorRepository counsellorRepository;

    @Override
    public DashboardResponse getDashboard(Integer counsellorId) {
        log.info("Fetching all enquiries for counsellor ID {}", counsellorId);
        if (counsellorId == null || counsellorId <= 0) {
            throw new IllegalArgumentException("Invalid counsellor ID");
        }
        if(counsellorRepository.findById(counsellorId).isEmpty()) {
            throw new RuntimeException("Counsellor not found with ID: " + counsellorId);
        }
        DashboardResponse response = new DashboardResponse();

        response.setTotal(enquiryRepo.countByCounsellorCounsellorId(counsellorId));

        response.setOpen(enquiryRepo.countByCounsellorCounsellorIdAndStatus(
                        counsellorId, Status.OPEN));

        response.setClosed(enquiryRepo.countByCounsellorCounsellorIdAndStatus(
                        counsellorId, Status.CLOSED));

        response.setLost(enquiryRepo.countByCounsellorCounsellorIdAndStatus(
                        counsellorId, Status.LOST));

        return response;
    }
}


