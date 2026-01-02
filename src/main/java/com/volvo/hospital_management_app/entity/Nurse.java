package com.volvo.hospital_management_app.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

@Entity
    public class Nurse {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String shift;

        @ManyToOne
        @JoinColumn(name = "hospital_id")
        private Hospital hospital;


}
