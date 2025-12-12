package com.pm.patient_service.mapper;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.dto.PatientResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class Mapper {

    public static PatientResponseDTO mapEntityToDTO(Patient patientEntity){
        PatientResponseDTO responseDTO= new PatientResponseDTO();
        responseDTO.setId(patientEntity.getId().toString());
        responseDTO.setName(patientEntity.getName());
        responseDTO.setAddress(patientEntity.getAddress());
        responseDTO.setEmail(patientEntity.getEmail());
        responseDTO.setDateOfBirth(patientEntity.getDateOfBirth().toString());
        responseDTO.setRegisteredDate(patientEntity.getRegisteredDate().toString());
        return responseDTO;
    }
    public static Patient mapDtoToEntity(PatientRequestDTO requestDTO){
        Patient patientEntity = new Patient();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        patientEntity.setName(requestDTO.getName());
        patientEntity.setAddress(requestDTO.getAddress());
        patientEntity.setEmail(requestDTO.getEmail());
        patientEntity.setDateOfBirth(LocalDate.parse(requestDTO.getDateOfBirth(), formatter));
        patientEntity.setRegisteredDate(LocalDate.parse(requestDTO.getRegisteredDate(), formatter));
        return patientEntity;
    }

}
