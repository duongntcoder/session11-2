package com.example.session11_1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class PatientDTO {

    @NotBlank(message = "Patient name is required")
    private String fullName;

    @Min(value = 0, message = "Age must be greater than or equal to 0")
    private Integer age;

    public PatientDTO() {
    }

    public String getFullName() {
        return fullName;
    }

    public Integer getAge() {
        return age;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}