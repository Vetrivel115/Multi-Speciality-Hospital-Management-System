package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Appointment;

public interface AppointmentService {
    Appointment createAppointment(Appointment appointment);
    List<Appointment> getAppointmentsByStatus(String status);
    Appointment getAppointmentById(Long id);
    Appointment updateAppointment(Long id,Appointment appointment);
}
