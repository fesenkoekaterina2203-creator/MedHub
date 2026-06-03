package com.example.medhub.mapper;


import com.example.medhub.dto.DoctorDTO;
import com.example.medhub.model.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    @Mapping(source = "clinicId", target = "clinic.id") // Добавить это
    Doctor toEntity(DoctorDTO doctorDTO);

    @Mapping(source = "clinic.id", target = "clinicId") // И это
    DoctorDTO toDTO(Doctor doctor);
}
