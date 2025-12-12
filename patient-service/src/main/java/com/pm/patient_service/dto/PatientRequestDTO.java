package com.pm.patient_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

public class PatientRequestDTO {
    @NotBlank (message = "Name should not be blank")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    String name;
    String address;
    @NotBlank
    @Email(message = "Email should be valid")
    String email;
    @NotBlank(message = "Date of birth is required")
    @JsonProperty("dateOfBirth")
    String dob;
    @NotBlank
    @JsonProperty("registeredDate")
    String registeredDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDateOfBirth() {
        return dob;
    }

    public void setDateOfBirth(String dob) {
        this.dob = dob;
    }


    public String getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }
}
