package com.hospital.Hospital.controller;

import com.hospital.Hospital.entity.Doctor;
import com.hospital.Hospital.service.HospitalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final HospitalService service;

    public DoctorController(HospitalService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Doctor> create(@RequestBody Doctor doctor) {
        // ✅ Admin-only endpoint: role removed, accessible to authenticated users
        Doctor saved = service.addDoctor(doctor);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> list() {
        return ResponseEntity.ok(service.listDoctors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> get(@PathVariable Integer id) {
        Doctor d = service.getDoctorById(id);
        return (d != null) ? ResponseEntity.ok(d) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> update(@PathVariable Integer id, @RequestBody Doctor doctor) {
        Doctor existing = service.getDoctorById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setName(doctor.getName());
        existing.setSpecialization(doctor.getSpecialization());
        service.updateDoctor(existing);
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/patients")
    public ResponseEntity<?> getPatients(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getPatientsByDoctorId(id));
    }
}
