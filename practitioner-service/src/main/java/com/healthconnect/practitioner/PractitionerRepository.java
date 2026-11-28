package com.healthconnect.practitioner;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PractitionerRepository
        extends JpaRepository<Practitioner, Long> {

    Optional<Practitioner> findByEmail(String email);

    boolean existsByEmail(String email);
}