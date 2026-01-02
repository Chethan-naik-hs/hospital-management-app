package com.volvo.hospital_management_app.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.util.List;

@Entity
    public class Hospital {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String location;

        @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
        private List<Doctor> doctors;

        @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
        private List<Nurse> nurses;

        @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
        private List<Patient> patients;



}

