package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.MedicalRecordRepository;
import com.examly.springapp.repository.PatientRepository;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService{
    private final MedicalRecordRepository medicalRepo;
    private final PatientRepository patientRepo;

    public MedicalRecordServiceImpl(MedicalRecordRepository medicalRepo,PatientRepository patientRepo) {
        this.medicalRepo = medicalRepo;
        this.patientRepo = patientRepo;
    }
    
    public MedicalRecord createMedicalRecord(MedicalRecord medicalRecord){
        Long id = medicalRecord.getPatient().getId();
        Patient patient = patientRepo.findById(id).orElseThrow(()->new RuntimeException("Not Found"));
        medicalRecord.setPatient(patient);
        return medicalRepo.save(medicalRecord);
    }

    public List<MedicalRecord> getMedicalRecordByPatient(Long patientId){
        List<MedicalRecord> medicalRecords = medicalRepo.findByPatientId(patientId);
        if(medicalRecords.isEmpty()){
            throw new RuntimeException("Not Found");
        }
        return medicalRecords;
    }

    public MedicalRecord getMedicalRecordById(Long id){
        MedicalRecord medicalRecord = medicalRepo.findById(id).orElseThrow(()-> new RuntimeException("Not found"));
        return medicalRecord;
    }

    public MedicalRecord updatMedicalRecord(Long id,MedicalRecord updatedMedicalRecord){
        MedicalRecord exisistingMedicalRecord = medicalRepo.findById(id).orElseThrow(()->new RuntimeException("Not Found"));
        exisistingMedicalRecord.setDiagnosis(updatedMedicalRecord.getDiagnosis());
        return medicalRepo.save(exisistingMedicalRecord);
    }
    
}
