package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.model.Doctor;
import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.AppointmentRepository;
import com.examly.springapp.repository.DoctorRepository;
import com.examly.springapp.repository.PatientRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService{
    private final AppointmentRepository appointmentRepo;
    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepo, DoctorRepository doctorRepo,
            PatientRepository patientRepo) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }

    public Appointment createAppointment(Appointment appointment){
        
        Long patientId = appointment.getPatient().getId();
        Long doctorId = appointment.getPatient().getId();

        Patient patient = patientRepo.findById(patientId).orElseThrow(()-> new RuntimeException("Not Found"));
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(()-> new RuntimeException("Not Found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        return appointmentRepo.save(appointment);

    }

    public List<Appointment> getAppointmentsByStatus(String status){
        List<Appointment> appointments = appointmentRepo.findByStatus(status);
        if(appointments.isEmpty()){
            throw new RuntimeException("Not Found");
        }
        return appointments;
    }

    public Appointment getAppointmentById(Long id){
        return appointmentRepo.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
    }

    public Appointment updateAppointment(Long id,Appointment appointment){
        Appointment existingAppointment = appointmentRepo.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
        existingAppointment.setAppointmentTime(appointment.getAppointmentTime());
        existingAppointment.setNotes(appointment.getNotes());
        existingAppointment.setStatus(appointment.getStatus());

        Long patientId = appointment.getPatient().getId();
        Long doctorId = appointment.getDoctor().getId();

        Patient patient = patientRepo.findById(patientId).get();
        Doctor doctor = doctorRepo.findById(doctorId).get();
        existingAppointment.setDoctor(doctor);
        existingAppointment.setPatient(patient);

        return appointmentRepo.save(existingAppointment);
    }
}
