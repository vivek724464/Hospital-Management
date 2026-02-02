package com.hospital.Hospital.controller;

import com.hospital.Hospital.entity.Patient;
import com.hospital.Hospital.service.HospitalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ✅ RestController annotation
@RequestMapping("/api/patients")
public class PatientController {

    private final HospitalService service;

    public PatientController(HospitalService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Patient> create(@RequestBody Patient patient) {
        Patient saved = service.addPatient(patient);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Patient>> list() {
        return ResponseEntity.ok(service.listPatients());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> get(@PathVariable Integer id) {
        Patient p = service.getPatientById(id);
        return (p != null) ? ResponseEntity.ok(p) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> update(@PathVariable Integer id, @RequestBody Patient patient) {
        Patient existing = service.getPatientById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setDisease(patient.getDisease());
        service.updatePatient(existing);
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    // assign existing patient to existing doctor
    @PostMapping("/{patientId}/assign/{doctorId}")
    public ResponseEntity<Void> assignToDoctor(@PathVariable Integer patientId, @PathVariable Integer doctorId) {
        service.assignPatientToDoctor(doctorId, patientId); // note: service expects (doctorId, patientId)
        return ResponseEntity.ok().build();
    }
}
