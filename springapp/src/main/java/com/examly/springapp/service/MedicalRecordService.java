package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService  {
    MedicalRecord createMedicalRecord(MedicalRecord m);
    List<MedicalRecord> getMedicalRecordByPatient(Long patientId);
    MedicalRecord getMedicalRecordById(Long id);
    MedicalRecord updatMedicalRecord(Long id,MedicalRecord updatedMedicalRecord);
}
