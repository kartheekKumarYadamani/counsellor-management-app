package org.belenits.counsellormanagementapp.config;

import org.belenits.counsellormanagementapp.dto.CounsellorDto;
import org.belenits.counsellormanagementapp.entity.Counsellor;
import org.springframework.stereotype.Component;

@Component
public class CounsellorMapper {

    public CounsellorDto convertToDto(Counsellor counsellor){

        CounsellorDto dto=new CounsellorDto();

        dto.setCounsellorId(counsellor.getCounsellorId());
        dto.setName(counsellor.getName());
        dto.setEmail(counsellor.getEmail());
        dto.setPassword(counsellor.getPassword());
        dto.setPhoneNo(counsellor.getPhoneNo());

        return dto;
    }

    public Counsellor convertToEntity(CounsellorDto dto){

        Counsellor counsellor=new Counsellor();

        counsellor.setCounsellorId(dto.getCounsellorId());
        counsellor.setName(dto.getName());
        counsellor.setEmail(dto.getEmail());
        counsellor.setPassword(dto.getPassword());
        counsellor.setPhoneNo(dto.getPhoneNo());

        return counsellor;
    }

}