package com.Dapp.medical_service_app.controller;

import com.Dapp.medical_service_app.model.Doctor;
import com.Dapp.medical_service_app.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DoctorController {

   private DoctorService service;
    @Autowired
    public DoctorController(DoctorService service) {
        this.service = service;
    }
    @PostMapping("/doctor")
    public Doctor saveDoctor(@RequestBody Doctor doctor){
        return service.addDoctor(doctor);
    }
    @GetMapping("/doctors")
    public List<Doctor> getAllDoctors(){
        return service.getAllDoctors();
    }
    @GetMapping("/doctor/{id}")
    public Doctor getDoctorById(@PathVariable int id){
    return service.getDoctorById(id);
    }
    @PutMapping("/doctor/{id}")
    public Doctor updateDoctor(@PathVariable int id,@RequestBody Doctor doctor){
        return service.updateDoctor(id,doctor);
    }
    @DeleteMapping("/doctor/{id}")
    public Doctor deleteDoctor(@PathVariable int id){
        return service.deleteDoctor(id);
    }


}
