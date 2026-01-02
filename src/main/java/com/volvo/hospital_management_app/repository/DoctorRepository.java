package com.volvo.hospital_management_app.repository;

import com.volvo.hospital_management_app.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
