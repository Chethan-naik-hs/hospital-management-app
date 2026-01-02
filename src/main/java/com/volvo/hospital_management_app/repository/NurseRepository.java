package com.volvo.hospital_management_app.repository;

import com.volvo.hospital_management_app.entity.Nurse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NurseRepository extends JpaRepository<Nurse, Long> {}
