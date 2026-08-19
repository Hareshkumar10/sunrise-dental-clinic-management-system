package com.hareshkumar.sunrisedental.backend.patient;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import com.hareshkumar.sunrisedental.domain.Gender;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class PatientServiceTest {
    @Test
    void createGeneratesPatientNumberAndPersistsValidRecord() {
        PatientRepository repository=mock(PatientRepository.class);
        PatientData input=valid(null,null);
        PatientData saved=valid(12L,"P000012");
        when(repository.nextNumber()).thenReturn(12L);
        when(repository.insert("P000012",input)).thenReturn(12L);
        when(repository.find(12L)).thenReturn(Optional.of(saved));
        PatientData result=new PatientService(repository).create(input);
        assertEquals("P000012",result.patientNumber());
        verify(repository).insert("P000012",input);
    }

    @Test
    void futureBirthDateIsRejectedBeforeDatabaseWrite() {
        PatientRepository repository=mock(PatientRepository.class);
        PatientData invalid=new PatientData(null,null,"Kavindi","Silva","2999-01-01",Gender.FEMALE,"12 Galle Road",null,"Colombo","+94 77 123 4567",null,null,null,null,true);
        assertThrows(IllegalArgumentException.class,()->new PatientService(repository).create(invalid));
        verify(repository,never()).insert(any(),any());
    }

    private PatientData valid(Long id,String number){return new PatientData(id,number,"Kavindi","Silva","1995-04-16",Gender.FEMALE,"12 Galle Road",null,"Colombo","+94 77 123 4567","kavindi@example.lk",null,null,null,true);}
}
