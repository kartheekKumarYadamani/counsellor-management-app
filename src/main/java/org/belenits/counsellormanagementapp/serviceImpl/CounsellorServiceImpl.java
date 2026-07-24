package org.belenits.counsellormanagementapp.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.belenits.counsellormanagementapp.config.CounsellorMapper;
import org.belenits.counsellormanagementapp.dto.CounsellorDto;
import org.belenits.counsellormanagementapp.dto.LoginRequestDto;
import org.belenits.counsellormanagementapp.dto.RegisterRequestDto;
import org.belenits.counsellormanagementapp.entity.Counsellor;
import org.belenits.counsellormanagementapp.exception.EmailNotFoundException;
import org.belenits.counsellormanagementapp.repository.CounsellorRepository;
import org.belenits.counsellormanagementapp.service.CounsellorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CounsellorServiceImpl implements CounsellorService {

    private final CounsellorRepository counsellorRepository;
    private final CounsellorMapper counsellorMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Autowired
    private  JwtService jwtService;


    @Override
    public CounsellorDto register(RegisterRequestDto dto) {

        if (counsellorRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Counsellor counsellor = new Counsellor();

        counsellor.setName(dto.getName());
        counsellor.setEmail(dto.getEmail());
        counsellor.setPassword(passwordEncoder.encode(dto.getPassword()));
        counsellor.setPhoneNo(dto.getPhoneNo());
        counsellor.setActive(true);

        Counsellor saved = counsellorRepository.save(counsellor);

        return counsellorMapper.convertToDto(saved);

    }

    @Override
    public String login(LoginRequestDto dto) {

        Counsellor counsellor = counsellorRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new EmailNotFoundException("Email not found"));

        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword());

        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        if (authentication.isAuthenticated()) {
            log.info("User authenticated successfully");
            return jwtService.generateToken(counsellor.getEmail());
        } else {
            throw new RuntimeException("Authentication failed");
        }

//        if(!passwordEncoder.matches(dto.getPassword(), counsellor.getPassword())){
//            throw new RuntimeException("Invalid Password");
//        }

//        return counsellorMapper.convertToDto(counsellor);

    }

    @Override
    public CounsellorDto getCounsellorById(Integer id) {

        Counsellor counsellor = counsellorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Counsellor Not Found"));

        return counsellorMapper.convertToDto(counsellor);

    }

    @Override
    public List<CounsellorDto> getAllCounsellors(Pageable pageable) {

        return counsellorRepository.findAll(pageable).getContent().stream()
                .map(counsellorMapper::convertToDto).toList();

    }

    @Override
    public CounsellorDto updateCounsellor(Integer id,
                                          CounsellorDto dto) {

        Counsellor counsellor = counsellorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Counsellor Not Found"));

        counsellor.setName(dto.getName());
        counsellor.setPhoneNo(dto.getPhoneNo());
        counsellor.setPassword(passwordEncoder.encode(dto.getPassword()));


        Counsellor saved = counsellorRepository.save(counsellor);

        return counsellorMapper.convertToDto(saved);

    }

    @Override
    public CounsellorDto deleteCounsellor(Integer id) {

        Counsellor counsellor = counsellorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Counsellor Not Found"));

        counsellor.setActive(false);
        Counsellor saved = counsellorRepository.save(counsellor);

        return counsellorMapper.convertToDto(saved);
    }

    @Override
    public CounsellorDto getCounsellorByEmail(String email) {
        Optional<Counsellor> counsellor = counsellorRepository.findByEmail(email);
        return counsellor.map(counsellorMapper::convertToDto).orElse(null);
    }

}