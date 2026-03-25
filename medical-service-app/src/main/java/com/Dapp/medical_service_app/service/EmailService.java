package com.Dapp.medical_service_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendAppointmentConfirmation(String toUserEmail, String userUserName, String toDoctorEmail, String doctorName, String date, LocalTime startTime, LocalTime endTime, String reason) {
        // Send confirmation to user
        SimpleMailMessage userMessage = new SimpleMailMessage();
        userMessage.setTo(toUserEmail);
        userMessage.setSubject("Appointment Confirmation");
        userMessage.setText("Hello " + userUserName + ",\n\nYour appointment with Dr. " + doctorName +
                " is confirmed.\n\nDate: " + date +
                "\nTime: " + startTime + " to " + endTime +
                "\nReason: " + reason +
                "\n\nThank you!\nDoc Sphere App Team");
        mailSender.send(userMessage);

        // Send confirmation to doctor
        SimpleMailMessage doctorMessage = new SimpleMailMessage();
        doctorMessage.setTo(toDoctorEmail);
        doctorMessage.setSubject("New Appointment Scheduled");
        doctorMessage.setText("Hello Dr. " + doctorName + ",\n\nYou have a new appointment with " + userUserName +
                ".\n\nDate: " + date +
                "\nTime: " + startTime + " to " + endTime +
                "\nReason: " + reason +
                "\n\nThank you!\nDoc Sphere App Team");
        mailSender.send(doctorMessage);
    }

    public void sendAppointmentCancellation(String toUserEmail, String userUserName, String toDoctorEmail, String doctorName, String date, LocalTime startTime, LocalTime endTime, String reason) {
        // Send cancellation to user
        SimpleMailMessage userMessage = new SimpleMailMessage();
        userMessage.setTo(toUserEmail);
        userMessage.setSubject("Appointment Cancellation");
        userMessage.setText("Hello " + userUserName + ",\n\nYour appointment with Dr. " + doctorName +
                " has been cancelled.\n\nDate: " + date +
                "\nTime: " + startTime + " to " + endTime +
                "\nReason: " + reason +
                "\n\nThank you!\nZDoc Sphere App Team");
        mailSender.send(userMessage);

        // Send cancellation to doctor
        SimpleMailMessage doctorMessage = new SimpleMailMessage();
        doctorMessage.setTo(toDoctorEmail);
        doctorMessage.setSubject("Appointment Cancellation");
        doctorMessage.setText("Hello Dr. " + doctorName + ",\n\nThe appointment with " + userUserName +
                " has been cancelled.\n\nDate: " + date +
                "\nTime: " + startTime + " to " + endTime +
                "\nReason: " + reason +
                "\n\nThank you!\nDoc Sphere App Team");
        mailSender.send(doctorMessage);
    }
}
