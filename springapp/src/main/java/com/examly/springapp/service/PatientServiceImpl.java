package com.examly.springapp.service;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService{
    private final PatientRepository repo;

    public PatientServiceImpl(PatientRepository repo) {
        this.repo = repo;
    }

    public Patient createPatient(Patient p){
        return repo.save(p);
    }
    
    public Patient getPatientById(Long id){
        return repo.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
    }

    public void deletePatient(Long id) {
        Patient patient = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        repo.delete(patient);
    }

    public Patient updatePatient(Long id,Patient updatedPatient){
        Patient exsistingPatient = repo.findById(id).orElseThrow(()->new RuntimeException("Not Found"));
        exsistingPatient.setName(updatedPatient.getName());
        exsistingPatient.setAge(updatedPatient.getAge());
        exsistingPatient.setAddress(updatedPatient.getAddress());
        exsistingPatient.setEmail(updatedPatient.getEmail());
        exsistingPatient.setPhone(updatedPatient.getPhone());
        return repo.save(exsistingPatient);
    }
}