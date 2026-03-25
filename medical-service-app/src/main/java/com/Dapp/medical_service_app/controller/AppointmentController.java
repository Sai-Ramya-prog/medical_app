package com.Dapp.medical_service_app.controller;

import com.Dapp.medical_service_app.dto.AppointmentDTO;
import com.Dapp.medical_service_app.model.Appointment;
import com.Dapp.medical_service_app.model.Doctor;
import com.Dapp.medical_service_app.model.User;
import com.Dapp.medical_service_app.service.AppointmentService;
import com.Dapp.medical_service_app.service.DoctorService;
import com.Dapp.medical_service_app.service.EmailService;
import com.Dapp.medical_service_app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AppointmentController {
    AppointmentService service;
    EmailService emailService;
    UserService userService;
    DoctorService doctorService;
    @Autowired
    public AppointmentController(AppointmentService service,EmailService emailService,UserService userService, DoctorService doctorService) {
        this.service = service;
        this.emailService=emailService;
        this.userService = userService;
        this.doctorService = doctorService;
    }


    @PostMapping("/appointment")
    public Appointment saveAppointment(@RequestBody Appointment appointment) {
        Appointment savedAppointment = service.addAppointment(appointment);

        int userId=appointment.getUserId();
        int doctorId=appointment.getDoctorId();

        User user=userService.getUserByID(userId);
        Doctor doctor = doctorService.getDoctorById(doctorId);
        if (user != null && doctor != null) {
            emailService.sendAppointmentConfirmation(
                    user.getEmail(),
                    user.getName(),
                    doctor.getEmail(),
                    doctor.getName(),
                    appointment.getDate(),
                    appointment.getStartTime(),
                    appointment.getEndTime(),
                    appointment.getReason()
            );
        }

        return savedAppointment;
    }
    @DeleteMapping("/appointment/{id}")
    public Appointment deleteAppointment(@PathVariable int id){
        Appointment appointment= service.getAppointmentById(id);
        if(appointment==null){
            throw new RuntimeException("Appointment not found with id:"+id);
        }
        int userId=appointment.getUserId();
        int doctorId=appointment.getDoctorId();

        User user=userService.getUserByID(userId);
        Doctor doctor = doctorService.getDoctorById(doctorId);
        Appointment deleted = service.deleteAppointment(id);

        try{
            if(user!=null && doctor!=null && user.getEmail()!=null &&!user.getEmail().isEmpty()){
                emailService.sendAppointmentCancellation(
                        user.getEmail(),
                        user.getName(),
                        doctor.getEmail(),
                        doctor.getName(),
                        appointment.getDate(),
                        appointment.getStartTime(),
                        appointment.getEndTime(),
                        appointment.getReason()
                );
            }
        }catch(Exception e){
            System.out.println("Failed to send cancellation email: "+e.getMessage());
        }
        return deleted;
    }

    @GetMapping("/appointments/user/{userId}")
    public List<AppointmentDTO> getAppointmentsByUser(@PathVariable int userId) {
        return service.getAppointmentsByUser(userId);
    }
//    @GetMapping("/appointments")
//    public List<Appointment> getAppointments(){
//        return service.getAllAppointments();
//    }


//    @PutMapping("/appointment/{id}")
//    public  Appointment updateAppointment(@PathVariable int id,@RequestBody Appointment appointment){
//        return service.updateAppointment(id,appointment);
//    }


}
