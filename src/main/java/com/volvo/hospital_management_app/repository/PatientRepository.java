package com.volvo.hospital_management_app.repository;

import com.volvo.hospital_management_app.entity.Doctor;
import com.volvo.hospital_management_app.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
