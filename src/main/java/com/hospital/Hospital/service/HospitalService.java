package com.hospital.Hospital.service;

import com.hospital.Hospital.entity.Doctor;
import com.hospital.Hospital.entity.Patient;
import com.hospital.Hospital.repository.DoctorRepository;
import com.hospital.Hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalService {

    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;

    public HospitalService(DoctorRepository doctorRepo, PatientRepository patientRepo) {
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }


    public Doctor addDoctor(Doctor doctor) { return doctorRepo.save(doctor); }
    public List<Doctor> listDoctors() { return doctorRepo.findAll(); }
    public Doctor getDoctorById(Integer id) { return doctorRepo.findById(id).orElse(null); }
    public Doctor updateDoctor(Doctor doctor) { return doctorRepo.save(doctor); }
    public void deleteDoctor(Integer id) { doctorRepo.deleteById(id); }

    // Patient Methods
    public Patient addPatient(Patient patient) { return patientRepo.save(patient); }
    public Patient addPatient(Patient patient, Integer doctorId) {
        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        patient.setDoctor(doctor);
        return patientRepo.save(patient);
    }
    public List<Patient> listPatients() { return patientRepo.findAll(); }
    public Patient getPatientById(Integer id) { return patientRepo.findById(id).orElse(null); }
    public Patient updatePatient(Patient patient) { return patientRepo.save(patient); }
    public void deletePatient(Integer id) { patientRepo.deleteById(id); }

    public List<Patient> getPatientsByDoctorId(Integer doctorId) {
        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return doctor.getPatients();
    }

    public void assignPatientToDoctor(Integer doctorId, Integer patientId) {
        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        patient.setDoctor(doctor);
        patientRepo.save(patient);
    }
}
