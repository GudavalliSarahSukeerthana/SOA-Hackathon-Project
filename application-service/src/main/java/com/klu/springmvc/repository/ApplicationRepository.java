
package com.klu.springmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.springmvc.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}
