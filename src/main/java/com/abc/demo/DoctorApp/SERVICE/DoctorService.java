package com.abc.demo.DoctorApp.SERVICE;

import org.springframework.stereotype.Service;

import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;

@Service
public class DoctorService {

    public DoctorEntity createDoctor() {
        DoctorEntity doctor = new DoctorEntity();
        doctor.setId(1);
        doctor.setName("Ramesh");

        return doctor;
    }

    public String readAllDoctors() {
        return "All doctors data";
    }

    public DoctorEntity readParticularDoctor() {
        DoctorEntity doctor = new DoctorEntity();
        doctor.setId(1);
        doctor.setName("saisri");

        return doctor;
    }

    public String deleteParticularDoctor() {
        return "Doctor deleted successfully";
    }
}