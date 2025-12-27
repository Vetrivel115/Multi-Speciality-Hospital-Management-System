package com.examly.springapp.service;

import com.examly.springapp.model.Patient;

public interface PatientService {
    Patient createPatient(Patient p);
    Patient getPatientById(Long id);
    Patient updatePatient(Long id,Patient updatedPatient);
    void deletePatient(Long id);
}
