package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController
{
    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @PostMapping
    ResponseEntity<Doctor> saveDoctor(@RequestBody Doctor d){
        try{
            Doctor doctor = service.saveDoctor(d);
            return ResponseEntity.status(201).body(doctor);
        }
        catch(Exception e){
            return ResponseEntity.status(400).build();
        }
    }
    
    @GetMapping
    ResponseEntity<List<Doctor>> getAllDoctors(){
        try{
            List<Doctor> doctors = service.getAllDoctors();
            return ResponseEntity.status(200).body(doctors);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    ResponseEntity<Doctor> getDoctorById(@PathVariable Long id){
        try{
            Doctor doctor = service.getDoctorById(id);
            return ResponseEntity.status(200).body(doctor);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    ResponseEntity<Doctor> updatedDoctor(@PathVariable Long id,@RequestBody Doctor d){
        try{
            Doctor exisitingDoctor = service.updateDoctor(id,d);
            return ResponseEntity.status(200).body(exisitingDoctor);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        try {
            service.deleteDoctor(id);
            return ResponseEntity.status(204).build();
        } 
        catch (RuntimeException e) {
            return ResponseEntity.status(404).build();
        }
    }


    @GetMapping("/page/{page}/{size}")
    public Page<Doctor> getDoctorsPagination(@PathVariable int page,@PathVariable int size){
        Pageable pageable = PageRequest.of(page, size);
        return service.getDoctorsPagination(pageable);
    }
}
