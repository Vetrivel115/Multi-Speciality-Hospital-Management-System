package com.examly.springapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Patient;
import com.examly.springapp.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id){
        try{
            Patient patient = service.getPatientById(id);
            return ResponseEntity.status(200).body(patient);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }

    }

    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient p){
        try{
            Patient patient = service.createPatient(p);
            return ResponseEntity.status(201).body(patient);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id,@RequestBody Patient p){
        try{
            Patient updatedPatient = service.updatePatient(id, p);
            return ResponseEntity.status(200).body(updatedPatient);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        try {
            service.deletePatient(id);
            return ResponseEntity.status(204).build();
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(404).build();
        }
    }

}
