package com.Dapp.medical_service_app.service;

import com.Dapp.medical_service_app.dto.AppointmentDTO;
import com.Dapp.medical_service_app.model.Appointment;
import com.Dapp.medical_service_app.model.Doctor;
import com.Dapp.medical_service_app.model.User;
import com.Dapp.medical_service_app.repo.AppointmentRepo;
import com.Dapp.medical_service_app.repo.DoctorRepo;
import com.Dapp.medical_service_app.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {
    private AppointmentRepo repo;
    private DoctorRepo drepo;
    private UserRepository urepo;

    @Autowired
    public AppointmentService(AppointmentRepo repo,DoctorRepo drepo,UserRepository urepo) {
        this.repo = repo;
        this.drepo=drepo;
        this.urepo=urepo;
    }

    public Appointment addAppointment(Appointment appointment){
        return repo.save(appointment);
    }
    public List<Appointment> getAllAppointments(){
        return repo.findAll();
    }
    public Appointment getAppointmentById(int id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("Appointment not found with id"));
    }
    public Appointment updateAppointment(int id,Appointment appointment){
        Appointment appointment1=repo.findById(id).orElseThrow(()->new RuntimeException("Appointment not found with id"));

        appointment1.setDate(appointment.getDate());
        appointment1.setId(appointment.getId());
        appointment1.setStatus(appointment.getStatus());
        appointment1.setUserId(appointment.getUserId());
        appointment1.setDoctorId(appointment.getDoctorId());
        appointment1.setStartTime(appointment.getStartTime());
        appointment1.setEndTime(appointment.getEndTime());
        appointment1.setReason(appointment.getReason());
        return repo.save(appointment1);

    }
    public Appointment deleteAppointment(int id){
        Appointment appointment=repo.findById(id).orElseThrow(()->new RuntimeException("Appointment not found with id"));
         repo.deleteById(id);
         return appointment;
    }

    private AppointmentDTO convertToDTO(Appointment appointment) {
        Doctor doctor = drepo.findById(appointment.getDoctorId()).orElse(null);
        User user = urepo.findById(appointment.getUserId()).orElse(null);

        AppointmentDTO dto = new AppointmentDTO();
        dto.setId(appointment.getId());
        dto.setDoctorId(appointment.getDoctorId());
        dto.setDoctorName(doctor != null ? doctor.getName() : "Unknown Doctor");
        dto.setUserId(appointment.getUserId());
        dto.setUserName(user != null ? user.getName() : "Unknown User");
        dto.setDate(appointment.getDate());
        dto.setStatus(appointment.getStatus());

        return dto;
    }

    public List<AppointmentDTO> getAppointmentsByUser(int userId) {
        List<Appointment> appointments = repo.findByUserId(userId);
        List<AppointmentDTO> appointmentDTOs = new ArrayList<>();

        for (Appointment appointment : appointments) {
            appointmentDTOs.add(convertToDTO(appointment));
        }

        return appointmentDTOs;
    }

}
