
package com.klu.springmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.springmvc.entity.Verification;

public interface VerificationRepository extends JpaRepository<Verification, Long> {
}
