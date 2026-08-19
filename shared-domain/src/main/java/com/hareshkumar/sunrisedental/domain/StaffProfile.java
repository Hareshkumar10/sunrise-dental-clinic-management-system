package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.time.LocalDate;

public final class StaffProfile {
    private final Long id;
    private final Long userId;
    private final String staffNumber;
    private final String firstName;
    private final String lastName;
    private final String city;
    private final String jobTitle;
    private final LocalDate joinedDate;

    public StaffProfile(Long id, Long userId, String staffNumber, String firstName,
                        String lastName, String city, String jobTitle, LocalDate joinedDate) {
        if (userId == null) throw new IllegalArgumentException("User ID is required");
        this.id = id;
        this.userId = userId;
        this.staffNumber = DomainValidation.required(staffNumber, "Staff number", 20);
        this.firstName = DomainValidation.required(firstName, "First name", 60);
        this.lastName = DomainValidation.required(lastName, "Last name", 60);
        this.city = DomainValidation.required(city, "City", 80);
        this.jobTitle = DomainValidation.optional(jobTitle, "Job title", 80);
        this.joinedDate = joinedDate;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getStaffNumber() { return staffNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }
    public String getCity() { return city; }
    public String getJobTitle() { return jobTitle; }
    public LocalDate getJoinedDate() { return joinedDate; }
}
