package com.example.medhub.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClinicDTO {
    private Long id;
    private AddressDTO address;

    @NotBlank(message = "Название клиники обязательно")
    private String name;
    private String city;
    private String street;
    private String houseNumber;
    private String phone;

}