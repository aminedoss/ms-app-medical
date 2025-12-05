package com.service.patientservice.service;



import com.service.patientservice.entities.Patient;

import java.util.List;

public interface IServicePatient {

    public Patient addPatient(Patient patient);
    public List<Patient> getAllPatients();
}
