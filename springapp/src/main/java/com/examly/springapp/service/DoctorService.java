package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Doctor;

public interface DoctorService{
    Doctor saveDoctor(Doctor doctor);
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(Long id);
    Doctor updateDoctor(Long id,Doctor doctor);
    void deleteDoctor(Long id);
    Page<Doctor> getDoctorsPagination(Pageable pageable);
}
