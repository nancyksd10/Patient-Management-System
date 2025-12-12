package com.pm.patient_service.controller;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.service.PatientService;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
//@Tag(name ="Patient", description ="API for managing patient")
@OpenAPIDefinition(
        info =@Info(
                title = "Patient Management System"
        ),
        tags = {
                @Tag(name = "Patient Service", description = "API for managing patient")
        }
)

public class Controller {
    Logger logger = LoggerFactory.getLogger(PatientService.class);

//    public Controller(PatientService patientService) {
//        this.patientService = patientService;
//    }
//
//    private PatientService patientService;
    @Autowired PatientService patientService;
    @Operation(summary = "Get patients")
    @GetMapping("/getPatient")
    public ResponseEntity<List<PatientResponseDTO>> getAllPatients(){
        List<PatientResponseDTO> responseDTOS = patientService.getAll();
        return ResponseEntity.ok().body(responseDTOS);
    }

    @Operation(summary = "Create a new Patient")
    @PostMapping("/createPatients")
    public ResponseEntity<PatientResponseDTO> addPatient(
            @RequestBody @Valid PatientRequestDTO requestDTO){
        System.out.println(requestDTO);
        PatientResponseDTO responseDTO = patientService.createPatient(requestDTO);
        return ResponseEntity.ok().body(responseDTO);
    }
    @Operation(summary = "Update a patient")
    @PutMapping("/updatePatients/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id,
            @RequestBody PatientRequestDTO requestDTO){
        PatientResponseDTO responseDTO = patientService.updatePatient(id, requestDTO);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Operation(summary = "Delete a patient")
    @DeleteMapping("deletePatient/{id}")
    public ResponseEntity deletePatient(@PathVariable UUID id){
        patientService.deletePatient(id);
        return ResponseEntity.ok().body(null);
    }
}
