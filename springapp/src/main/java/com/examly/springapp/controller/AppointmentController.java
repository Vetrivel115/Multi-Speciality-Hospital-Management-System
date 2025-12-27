package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment a){
        try{
            Appointment appointment = service.createAppointment(a);
            return ResponseEntity.status(201).body(appointment);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus(@PathVariable String status){
        try{
            List<Appointment> appointments = service.getAppointmentsByStatus(status);
            return ResponseEntity.status(200).body(appointments);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(204).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentsById(@PathVariable Long id){
        try{
            Appointment appointment = service.getAppointmentById(id);
            return ResponseEntity.status(200).body(appointment);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id,@RequestBody Appointment appointment){
        try{
            Appointment updated = service.updateAppointment(id, appointment);
            return ResponseEntity.status(200).body(updated);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

}
