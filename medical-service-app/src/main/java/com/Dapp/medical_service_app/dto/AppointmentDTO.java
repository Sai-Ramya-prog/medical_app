package com.Dapp.medical_service_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentDTO {
    private int id;
    private int doctorId;
    private String doctorName;
    private String userName;
    private int userId;
    private String date;
    private String status;
    private LocalTime startTime;
    private LocalTime endTime;
    private String reason;
}
