package com.project.hms.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.hms.model.Patient;
import com.project.hms.service.PatientService;
@RestController
@RequestMapping("/patients")
public class PatientController {
	private PatientService service;
	public PatientController(PatientService service) {
		super();
		this.service = service;
	}
	@PostMapping
	public ResponseEntity<?> savePatient(@RequestBody Patient patient){
		Patient obj = service.savePatient(patient);
		if(obj != null) {
			return new ResponseEntity<>("Patient added",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Error in Adding patient",HttpStatus.FORBIDDEN);
		}
	}
	@GetMapping
	public ResponseEntity<?> findAllPatients(){
		List<Patient> Patients = service.findAllPatients();
		if(Patients.size() != 0) {
			return new ResponseEntity<>(Patients,HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("No Patients Found",HttpStatus.NO_CONTENT);
		}
 	}
	@GetMapping("/{id}")
	public ResponseEntity<?>findPatientById(@PathVariable int id){
		Patient obj = service.findPatientById(id);
		if(obj.getId() != 0) {
			return new ResponseEntity<>(obj,HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("Patient Not Found",HttpStatus.NOT_FOUND);
		}
	}
}
