package org.belenits.counsellormanagementapp.repository;

import org.belenits.counsellormanagementapp.entity.Counsellor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CounsellorRepository extends JpaRepository<Counsellor, Integer> {
    Optional<Counsellor> findByEmail(String email);

    boolean existsByEmail(String email);
}