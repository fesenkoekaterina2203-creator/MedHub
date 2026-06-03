package com.example.medhub;


import com.example.medhub.dto.ClinicDTO;
import com.example.medhub.mapper.ClinicMapper;
import com.example.medhub.model.Clinic;
import com.example.medhub.repository.ClinicRepository;
import com.example.medhub.service.ClinicService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClinicServiceTest {

    @Mock
    private ClinicRepository clinicRepository;

    @Mock
    private ClinicMapper clinicMapper;

    @InjectMocks
    private ClinicService clinicService;

    @Test
    void shouldReturnAllClinics() {
        Clinic clinic1 = new Clinic();
        clinic1.setId(1L);
        clinic1.setName("Клиника 1");

        when(clinicRepository.findAll()).thenReturn(List.of(clinic1));

        ClinicDTO clinicDTO = new ClinicDTO();
        clinicDTO.setId(1L);
        clinicDTO.setName("Клиника 1");
        when(clinicMapper.toDTO(clinic1)).thenReturn(clinicDTO);

        List<ClinicDTO> result = clinicService.getAllClinics();

        assertEquals(1, result.size());
        assertEquals("Клиника 1", result.get(0).getName());
        verify(clinicRepository).findAll();
    }

    @Test
    void shouldReturnClinicById() {
        Clinic clinic = new Clinic();
        clinic.setId(1L);
        clinic.setName("Клиника 1");

        when(clinicRepository.findById(1L)).thenReturn(Optional.of(clinic));

        ClinicDTO clinicDTO = new ClinicDTO();
        clinicDTO.setId(1L);
        clinicDTO.setName("Клиника 1");
        when(clinicMapper.toDTO(clinic)).thenReturn(clinicDTO);

        ClinicDTO result = clinicService.getClinicById(1L);

        assertNotNull(result);
        assertEquals("Клиника 1", result.getName());
    }

    @Test
    void shouldCreateClinic() {
        ClinicDTO clinicDTO = new ClinicDTO();
        clinicDTO.setName("Новая клиника");

        Clinic clinic = new Clinic();
        clinic.setId(1L);
        clinic.setName("Новая клиника");

        when(clinicMapper.toEntity(clinicDTO)).thenReturn(clinic);
        when(clinicRepository.save(clinic)).thenReturn(clinic);
        when(clinicMapper.toDTO(clinic)).thenReturn(clinicDTO);

        ClinicDTO result = clinicService.saveClinic(clinicDTO);

        assertNotNull(result);
        assertEquals("Новая клиника", result.getName());
        verify(clinicRepository).save(clinic);
    }
}