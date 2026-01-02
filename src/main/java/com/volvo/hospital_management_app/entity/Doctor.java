package com.volvo.hospital_management_app.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.util.List;

@Entity
public class Doctor {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String specialization;

        @ManyToOne
        @JoinColumn(name = "hospital_id")
        private Hospital hospital;

        @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
        private List<Patient> patients;
    }
