package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService
{
    private final DoctorRepository repo;
    
    public DoctorServiceImpl(DoctorRepository repo) {
        this.repo = repo;
    }

    public Doctor saveDoctor(Doctor doctor){
        return repo.save(doctor);
    }

    public List<Doctor> getAllDoctors(){
        List<Doctor> doctors = repo.findAll();
        if(doctors.isEmpty()){
            throw new RuntimeException("Not Found");
        }
        else{
            return doctors;
        }
    }

    public Doctor getDoctorById(Long id){
        Doctor doctor = repo.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
        return doctor;
    }

    public Doctor updateDoctor(Long id,Doctor updatedDoctor){
        Doctor exisitingDoctor = repo.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
        exisitingDoctor.setName(updatedDoctor.getName());
        exisitingDoctor.setSpecialization(updatedDoctor.getSpecialization());
        exisitingDoctor.setRoomNumber(updatedDoctor.getRoomNumber());
        return repo.save(exisitingDoctor);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        repo.delete(doctor);
    }

    public Page<Doctor> getDoctorsPagination(Pageable pageable){
        return repo.findAll(pageable);
    }
}
