package com.Dapp.medical_service_app.service;

import com.Dapp.medical_service_app.model.Doctor;
import com.Dapp.medical_service_app.model.User;
import com.Dapp.medical_service_app.repo.DoctorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    public DoctorRepo repo;

    @Autowired
    public DoctorService(DoctorRepo repo){
        this.repo=repo;
    }

    public Doctor addDoctor(Doctor doctor){
        return repo.save(doctor);
    }
    public List<Doctor> getAllDoctors(){
        return repo.findAll();
    }
    public Doctor getDoctorById(int id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("Doctor not found with id"));
    }
    public Doctor deleteDoctor(int id){
        Doctor doctor=repo.findById(id).orElseThrow(()->new RuntimeException("Doctor not found with id"));
         repo.deleteById(id);
         return doctor;
    }
    public Doctor updateDoctor(int id, Doctor updatedDoctor) {
        Doctor doctor=repo.findById(id).orElseThrow(()->new RuntimeException("Doctor not found with id"));

        doctor.setName(updatedDoctor.getName());
        doctor.setAddress(updatedDoctor.getAddress());

        return repo.save(doctor);
    }
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return repo.findBySpecializationIgnoreCase(specialization);
    }


}
