package com.example.medhub.service;



import com.example.medhub.dto.DoctorDTO;
import com.example.medhub.exception.ResourceNotFoundException;
import com.example.medhub.mapper.DoctorMapper;
import com.example.medhub.model.Clinic;
import com.example.medhub.model.Doctor;
import com.example.medhub.repository.ClinicRepository;
import com.example.medhub.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Transactional
public class DoctorService{

    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;
    private final ClinicRepository clinicRepository;


    @Transactional(readOnly = true)
    public List<DoctorDTO> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(doctorMapper::toDTO)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public DoctorDTO getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .map(doctorMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Доктор с id " + id + " не найден"));
    }

    public DoctorDTO saveDoctor(DoctorDTO doctorDTO) {
        Doctor doctor = doctorMapper.toEntity(doctorDTO);
        if (doctorDTO.getClinicId() != null) {
            Clinic clinic = clinicRepository.findById(doctorDTO.getClinicId())
                    .orElseThrow(() -> new ResourceNotFoundException("Клиника не найдена"));
            doctor.setClinic(clinic);
        }

        Doctor savedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toDTO(savedDoctor);
    }

    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Невозможно удалить: доктор не найден");
        }
        doctorRepository.deleteById(id);
    }
    public List<DoctorDTO> getDoctorsSortedByRating() {
        return doctorRepository.findAllByOrderByRatingDesc().stream()
                .map(doctorMapper::toDTO)
                .toList();
    }
}
