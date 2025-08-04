package com.pm.patient_service.mapper;

import com.pm.patient_service.dto.PatientRequestDto;
import com.pm.patient_service.dto.PatientResponseDto;
import com.pm.patient_service.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
    public static PatientResponseDto toDto(Patient patient) {
        PatientResponseDto patientDto = new PatientResponseDto();
        patientDto.setId(patient.getId().toString());
        patientDto.setName(patient.getName());
        patientDto.setEmail(patient.getEmail());
        patientDto.setAddress(patient.getAddress());
//     patientDto.setBirthDate(patient.getBirthDate().toString());
        if (patient.getDateOfBirth() != null) {
            patientDto.setBirthDate(patient.getDateOfBirth().toString());
        } else {
            patientDto.setBirthDate(null); // or set a default like "N/A"
        }

//        if (patient.getRegisteredDate() != null) {
//            patientDto.setRegisteredDate(patient.getRegisteredDate().toString());
//        } else {
//            patientDto.setRegisteredDate(null);
//        }
        return patientDto;
    }

    public static Patient toModel(PatientRequestDto patientRequestDto) {
        Patient patient = new Patient();
        patient.setName(patientRequestDto.getName());
        patient.setEmail(patientRequestDto.getEmail());
        patient.setAddress(patientRequestDto.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientRequestDto.getRegisteredDate()));
        return patient;
    }
}

