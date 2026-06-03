package com.example.medhub.service;


import com.example.medhub.dto.PatientDTO;
import com.example.medhub.exception.ResourceNotFoundException;
import com.example.medhub.mapper.PatientMapper;
import com.example.medhub.model.Patient;
import com.example.medhub.repository.DoctorRepository;
import com.example.medhub.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

        private final PatientRepository patientRepository;
        private final PatientMapper patientMapper;
        private final DoctorRepository doctorRepository;

        @Transactional(readOnly = true)
        public List<PatientDTO> getAllPatients() {
            return patientRepository.findAll().stream()
                    .map(patientMapper::toDTO)
                    .collect(Collectors.toList());
        }
    @Transactional(readOnly = true)
    public PatientDTO getPatientById(Long id) {
        return patientRepository.findById(id)
                .map(patientMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Пациент с id " + id + " не найден"));
    }

    public PatientDTO savePatient(PatientDTO patientDTO) {
        Patient patient = patientMapper.toEntity(patientDTO);

        if (patientDTO.getDoctorId() != null) {
            doctorRepository.findById(patientDTO.getDoctorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Врач не найден"));
        }

        Patient savedPatient = patientRepository.save(patient);
        return patientMapper.toDTO(savedPatient);
    }

    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Пациент не найден");
        }
        patientRepository.deleteById(id);
    }


    }






