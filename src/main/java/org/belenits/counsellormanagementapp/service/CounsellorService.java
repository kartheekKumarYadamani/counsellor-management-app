package org.belenits.counsellormanagementapp.service;

import org.belenits.counsellormanagementapp.dto.CounsellorDto;
import org.belenits.counsellormanagementapp.dto.LoginRequestDto;
import org.belenits.counsellormanagementapp.dto.RegisterRequestDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CounsellorService {

    CounsellorDto register(RegisterRequestDto dto);

    CounsellorDto login(LoginRequestDto dto);

    CounsellorDto getCounsellorById(Integer id);

    List<CounsellorDto> getAllCounsellors(Pageable pageable);

    CounsellorDto updateCounsellor(Integer id, CounsellorDto dto);

    CounsellorDto deleteCounsellor(Integer id);

    CounsellorDto getCounsellorByEmail(String email);
}