package com.pm.patient_service.service;

import com.fasterxml.jackson.databind.deser.CreatorProperty;
import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.exception.EmailAlreadyExistsException;
import com.pm.patient_service.exception.PatientNotFoundException;
import com.pm.patient_service.grpc.BillingServiceGrpcClient;
import com.pm.patient_service.kafka.KafkaProducer;
import com.pm.patient_service.mapper.Mapper;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PatientService {
//    private final PatientRepository patientRepository;
//
//    public PatientService(PatientRepository patientRepository) {
//        this.patientRepository = patientRepository;
//    }
    @Autowired PatientRepository patientRepository;
    @Autowired
    BillingServiceGrpcClient billingServiceGrpcClient;
    @Autowired
    KafkaProducer kafkaProducer;

    public List<PatientResponseDTO> getAll(){
        List<Patient> patients = patientRepository.findAll();
        return patients.stream().filter(Objects::nonNull)
                .map( Mapper::mapEntityToDTO)
                .collect(Collectors.toList());
    }
    public PatientResponseDTO createPatient(PatientRequestDTO requestDTO){
       if(patientRepository.existsByEmail(requestDTO.getEmail())){
            throw new EmailAlreadyExistsException("Email is already existing for this patient with email "+ requestDTO.getEmail());
        }
       Patient patient = Mapper.mapDtoToEntity(requestDTO);
        Patient newPatient =patientRepository.save(patient);
        billingServiceGrpcClient.createBillingAccount(newPatient.getId().toString(), newPatient.getName(), newPatient.getEmail());
        kafkaProducer.sendEvent(newPatient);
        return Mapper.mapEntityToDTO(newPatient);
    }
    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO requestDTO) {
        Patient patient =patientRepository.findById(id).orElseThrow(
                ()-> new PatientNotFoundException("Patient does not exists with id "+id));
        if(patientRepository.existsByEmail(requestDTO.getEmail())){
            throw new EmailAlreadyExistsException("Email is already existing for this patient with email "+ requestDTO.getEmail());
        }
        patient.setName(requestDTO.getName());
        patient.setEmail(requestDTO.getEmail());
        patient.setAddress(requestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(requestDTO.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(requestDTO.getRegisteredDate()));
        Patient updatedPatient = patientRepository.save(patient);
        return Mapper.mapEntityToDTO(updatedPatient);
    }
    public void deletePatient(UUID id){
        Patient patient = patientRepository.findById(id).orElseThrow(()->
                new PatientNotFoundException("Patient does not exists with id "+id));
        patientRepository.deleteById(id);
    }

}
