package com.example.medhub.mapper;


import com.example.medhub.dto.ClinicDTO;
import com.example.medhub.model.Clinic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
    public interface ClinicMapper {
    @Mapping(target = "address", source = "address")
    Clinic toEntity(ClinicDTO clinicDTO);

    ClinicDTO toDTO(Clinic clinic);
    }
