package com.example.medhub.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO {

    private Long id;
    @NotBlank(message = "Имя обязательно для заполнения")
    private String name;
    @NotBlank(message = "Фамилия обязательна для заполнения")
    private String lastName;
    @Email(message = "Email должен быть корректным")
    @NotBlank(message = "Email обязателен")
    private String email;
    @NotNull(message = "ID врача обязателен")
    private Long doctorId;
}
