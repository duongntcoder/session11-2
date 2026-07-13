package com.example.session11_1.controller;

import com.example.session11_1.dto.PatientDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@Slf4j
public class PatientController {

    @PostMapping
    public String addPatient(@Valid @RequestBody PatientDTO dto){

        log.info("New patient: {}", dto.getFullName());

        if(dto.getAge() > 120){
            log.warn("Patient age is unusually high: {}", dto.getAge());
        }

        return "Patient added successfully";
    }
}