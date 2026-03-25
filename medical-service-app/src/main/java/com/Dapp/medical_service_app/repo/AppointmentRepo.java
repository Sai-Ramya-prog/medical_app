package com.Dapp.medical_service_app.repo;

import com.Dapp.medical_service_app.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepo  extends JpaRepository<Appointment,Integer> {
    List<Appointment> findByUserId(int patientId);



}
