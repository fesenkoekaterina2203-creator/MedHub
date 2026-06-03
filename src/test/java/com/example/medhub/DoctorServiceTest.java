package com.example.medhub;
import com.example.medhub.dto.DoctorDTO;
import com.example.medhub.mapper.DoctorMapper;
import com.example.medhub.model.Doctor;
import com.example.medhub.repository.DoctorRepository;
import com.example.medhub.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private DoctorMapper doctorMapper;

    @InjectMocks
    private DoctorService doctorService;

    @Test
    void shouldReturnAllDoctors() {
        Doctor doctor1 = new Doctor();
        doctor1.setId(1L);
        doctor1.setName("Иван");

        when(doctorRepository.findAll()).thenReturn(List.of(doctor1));

        DoctorDTO doctorDTO = new DoctorDTO();
        doctorDTO.setId(1L);
        doctorDTO.setName("Иван");
        when(doctorMapper.toDTO(doctor1)).thenReturn(doctorDTO);

        List<DoctorDTO> result = doctorService.getAllDoctors();

        assertEquals(1, result.size());
        assertEquals("Иван", result.get(0).getName());
    }

    @Test
    void shouldReturnDoctorsSortedByRating() {
        Doctor doctor1 = new Doctor();
        doctor1.setId(1L);
        doctor1.setRating(5.0);

        when(doctorRepository.findAllByOrderByRatingDesc()).thenReturn(List.of(doctor1));

        DoctorDTO doctorDTO = new DoctorDTO();
        doctorDTO.setId(1L);
        doctorDTO.setRating(5.0);
        when(doctorMapper.toDTO(doctor1)).thenReturn(doctorDTO);

        List<DoctorDTO> result = doctorService.getDoctorsSortedByRating();

        assertEquals(1, result.size());
        assertEquals(5.0, result.get(0).getRating());
    }
}
