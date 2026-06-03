package com.example.medhub.mapper;

import com.example.medhub.dto.PatientDTO;
import com.example.medhub.model.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    @Mapping(source = "doctorId", target = "doctor.id") // Добавить это
    Patient toEntity(PatientDTO patientDTO);

    @Mapping(source = "doctor.id", target = "doctorId") // И это
    PatientDTO toDTO(Patient patient);
}
