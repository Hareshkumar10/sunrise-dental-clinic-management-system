package com.hareshkumar.sunrisedental.ui.patient;
import com.hareshkumar.sunrisedental.domain.Gender;
public record PatientRecord(Long id,String patientNumber,String firstName,String lastName,String dateOfBirth,Gender gender,String addressLine1,String addressLine2,String city,String contactNumber,String email,String emergencyContactName,String emergencyContactNumber,String medicalNotes,boolean active){public String fullName(){return firstName+" "+lastName;}}
