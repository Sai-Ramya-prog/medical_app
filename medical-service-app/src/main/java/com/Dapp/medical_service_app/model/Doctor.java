package com.Dapp.medical_service_app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
    @Column(nullable=false)
   private String name;
    @Column(nullable=false)
   private String address;
    @Column(nullable=false)
    private String specialization;
    @Column(nullable = false)
    private String email;

}
