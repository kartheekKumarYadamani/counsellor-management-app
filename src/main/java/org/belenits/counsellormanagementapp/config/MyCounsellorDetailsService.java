package org.belenits.counsellormanagementapp.config;

import org.belenits.counsellormanagementapp.entity.Counsellor;
import org.belenits.counsellormanagementapp.exception.EmailNotFoundException;
import org.belenits.counsellormanagementapp.repository.CounsellorRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class MyCounsellorDetailsService implements UserDetailsService {

    @Autowired
    private CounsellorRepository counsellorRepository;

    @Override
    public UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {
        Optional<Counsellor> counsellor=counsellorRepository.findByEmail(email);

        if(counsellor.isPresent()){
            return new User(counsellor.get().getEmail(),counsellor.get().getPassword(), List.of());
        }
        throw new EmailNotFoundException("User not found with email: " + email);
    }
}
