package com.example.medhub.dto;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDTO {

    private Long id;
    @NotNull
    private String name;
    @NotNull
    private String lastName;
    private String speciality;
    private  double rating;
    @NotNull
    private Long clinicId; // Связь через ID
}
