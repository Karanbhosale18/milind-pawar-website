package com.forms.appliedforms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.forms.appliedforms.model.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}