package com.hareshkumar.sunrisedental.backend.patient;

import com.hareshkumar.sunrisedental.domain.Patient;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientService {
    private final PatientRepository repository;
    public PatientService(PatientRepository repository) { this.repository=repository; }
    public List<PatientData> search(String query) { return repository.search(query==null?"":query); }

    @Transactional
    public PatientData create(PatientData input) {
        validate(input, "NEW");
        String number="P"+String.format("%06d",repository.nextNumber());
        long id=repository.insert(number,input);
        return repository.find(id).orElseThrow();
    }
    @Transactional
    public PatientData update(long id, PatientData input) {
        validate(input,input.patientNumber()==null?"EXISTING":input.patientNumber());
        repository.update(id,input);
        return repository.find(id).orElseThrow();
    }
    @Transactional public void deactivate(long id) { repository.deactivate(id); }

    private void validate(PatientData p,String number) {
        new Patient(p.id(),number,p.firstName(),p.lastName(),parse(p.dateOfBirth()),p.gender(),p.addressLine1(),p.addressLine2(),p.city(),p.contactNumber(),p.email(),p.emergencyContactName(),p.emergencyContactNumber(),p.medicalNotes(),p.active());
    }
    private LocalDate parse(String value) { return value==null||value.isBlank()?null:LocalDate.parse(value); }
}
