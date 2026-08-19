package com.hareshkumar.sunrisedental.backend.patient;

import com.hareshkumar.sunrisedental.domain.Gender;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PatientRepository {
    private static final String SELECT = """
            SELECT patient_id, patient_number, first_name, last_name, date_of_birth, gender,
                   address_line1, address_line2, city, contact_number, email,
                   emergency_contact_name, emergency_contact_number, medical_notes, active
            FROM patients
            """;
    private final JdbcTemplate jdbc;

    public PatientRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public List<PatientData> search(String query) {
        String term = "%" + query.trim() + "%";
        return jdbc.query(SELECT + " WHERE patient_number LIKE ? OR CONCAT(first_name,' ',last_name) LIKE ? OR contact_number LIKE ? OR email LIKE ? ORDER BY active DESC, last_name, first_name LIMIT 200",
                this::map, term, term, term, term);
    }

    public Optional<PatientData> find(long id) {
        return jdbc.query(SELECT + " WHERE patient_id=?", this::map, id).stream().findFirst();
    }

    public long nextNumber() {
        Long next = jdbc.queryForObject("SELECT COALESCE(MAX(patient_id),0)+1 FROM patients", Long.class);
        return next == null ? 1 : next;
    }

    public long insert(String number, PatientData p) {
        jdbc.update("""
                INSERT INTO patients (patient_number,first_name,last_name,date_of_birth,gender,address_line1,address_line2,city,contact_number,email,emergency_contact_name,emergency_contact_number,medical_notes,active)
                VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,TRUE)
                """, number,p.firstName(),p.lastName(),date(p.dateOfBirth()),enumName(p.gender()),p.addressLine1(),p.addressLine2(),p.city(),p.contactNumber(),p.email(),p.emergencyContactName(),p.emergencyContactNumber(),p.medicalNotes());
        return jdbc.queryForObject("SELECT patient_id FROM patients WHERE patient_number=?", Long.class, number);
    }

    public void update(long id, PatientData p) {
        jdbc.update("""
                UPDATE patients SET first_name=?,last_name=?,date_of_birth=?,gender=?,address_line1=?,address_line2=?,city=?,contact_number=?,email=?,emergency_contact_name=?,emergency_contact_number=?,medical_notes=?,active=? WHERE patient_id=?
                """,p.firstName(),p.lastName(),date(p.dateOfBirth()),enumName(p.gender()),p.addressLine1(),p.addressLine2(),p.city(),p.contactNumber(),p.email(),p.emergencyContactName(),p.emergencyContactNumber(),p.medicalNotes(),p.active(),id);
    }

    public void deactivate(long id) { jdbc.update("UPDATE patients SET active=FALSE WHERE patient_id=?", id); }

    private PatientData map(java.sql.ResultSet rs, int row) throws java.sql.SQLException {
        var dob=rs.getDate("date_of_birth"); String gender=rs.getString("gender");
        return new PatientData(rs.getLong("patient_id"),rs.getString("patient_number"),rs.getString("first_name"),rs.getString("last_name"),dob==null?null:dob.toLocalDate().toString(),gender==null?null:Gender.valueOf(gender),rs.getString("address_line1"),rs.getString("address_line2"),rs.getString("city"),rs.getString("contact_number"),rs.getString("email"),rs.getString("emergency_contact_name"),rs.getString("emergency_contact_number"),rs.getString("medical_notes"),rs.getBoolean("active"));
    }
    private Object date(String value) { return value==null||value.isBlank()?null:java.sql.Date.valueOf(value); }
    private String enumName(Enum<?> value) { return value==null?null:value.name(); }
}
