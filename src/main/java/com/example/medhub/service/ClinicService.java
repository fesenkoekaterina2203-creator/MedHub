package com.example.medhub.service;

import com.example.medhub.dto.ClinicDTO;
import com.example.medhub.exception.ResourceNotFoundException;
import com.example.medhub.mapper.ClinicMapper;
import com.example.medhub.model.Clinic;
import com.example.medhub.repository.ClinicRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClinicService {

    private final ClinicRepository clinicRepository;
    private final ClinicMapper clinicMapper;

    @Transactional(readOnly = true)
    public List<ClinicDTO> getAllClinics() {
        return clinicRepository.findAll().stream()
                .map(clinicMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClinicDTO getClinicById(Long id) {
        return clinicRepository.findById(id)
                .map(clinicMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Клиника с id " + id + " не найдена"));
    }

    @Transactional
    public ClinicDTO saveClinic(ClinicDTO clinicDTO) {
        Clinic clinic = clinicMapper.toEntity(clinicDTO);
        Clinic savedClinic = clinicRepository.save(clinic);
        return clinicMapper.toDTO(savedClinic);
    }

    @Transactional
    public void deleteClinic(Long id) {
        if (!clinicRepository.existsById(id)) {
            throw new ResourceNotFoundException("Клиника не найдена");
        }
        clinicRepository.deleteById(id);
    }
}