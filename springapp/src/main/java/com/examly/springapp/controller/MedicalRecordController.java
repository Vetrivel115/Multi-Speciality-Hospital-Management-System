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

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.service.MedicalRecordService;

@RestController
@RequestMapping("/medicalrecords")
public class MedicalRecordController {
    private final MedicalRecordService service;

    public MedicalRecordController(MedicalRecordService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MedicalRecord> createMedicalRecord(@RequestBody MedicalRecord m){
        try{
            MedicalRecord medicalRecord = service.createMedicalRecord(m);
            return ResponseEntity.status(201).body(medicalRecord);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getMedicalRecordByPatient(@PathVariable Long patientId){
        try{
            List<MedicalRecord> medicalRecords = service.getMedicalRecordByPatient(patientId);
            return ResponseEntity.status(200).body(medicalRecords);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(204).body("No medical records found");
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord> getMedicalRecordById(@PathVariable Long id){
        try{
            MedicalRecord medicalRecord = service.getMedicalRecordById(id);
            return ResponseEntity.status(200).body(medicalRecord);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord> updatMedicalRecord(@PathVariable Long id,@RequestBody MedicalRecord m){
        try{
            MedicalRecord medicalRecord = service.updatMedicalRecord(id, m);
            return ResponseEntity.status(200).body(medicalRecord);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    
}
