
package com.klu.springmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.springmvc.entity.Institution;

public interface InstitutionRepository extends JpaRepository<Institution, Long> {

}
