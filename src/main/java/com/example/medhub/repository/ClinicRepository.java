package com.example.medhub.repository;

import com.example.medhub.model.Clinic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

    @Repository
    public interface ClinicRepository extends JpaRepository<Clinic, Long> {
        List<Clinic> findByAddressCity(String city);

}
