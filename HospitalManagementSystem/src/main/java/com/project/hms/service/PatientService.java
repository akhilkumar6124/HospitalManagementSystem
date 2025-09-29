package com.project.hms.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.hms.model.Patient;
import com.project.hms.repository.PatientRepository;
@Service
public class PatientService {
	private PatientRepository repository;
	public PatientService(PatientRepository repository) {
		super();
		this.repository = repository;
	}
	public Patient savePatient(Patient patient) {
		return repository.save(patient);
	}
	public List<Patient> findAllPatients() {
		return repository.findAll();
	}
	public Patient findPatientById(int id) {
		return repository.findById(id).orElse(new Patient());
	}

}
