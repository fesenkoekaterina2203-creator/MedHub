package com.example.medhub.repository;


import com.example.medhub.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    List<Doctor> findBySpeciality(String speciality);

    List<Doctor> findByClinicId(Long clinicId);

    List<Doctor> findAllByOrderByRatingDesc();

    List<Doctor> findByClinicIdOrderByRatingDesc(Long clinicId);
}
