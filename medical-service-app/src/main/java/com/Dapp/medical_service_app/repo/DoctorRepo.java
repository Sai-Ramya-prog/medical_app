package com.Dapp.medical_service_app.repo;

import com.Dapp.medical_service_app.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepo  extends JpaRepository<Doctor,Integer> {
    List<Doctor> findBySpecializationIgnoreCase(String specialization);

}

