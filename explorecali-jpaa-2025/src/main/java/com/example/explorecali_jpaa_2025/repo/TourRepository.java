package com.example.explorecali_jpaa_2025.repo;

import com.example.explorecali_jpaa_2025.model.Difficulty;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.explorecali_jpaa_2025.model.Tour;

import java.util.List;

public interface TourRepository extends JpaRepository<Tour, Integer> {
    List<Tour> findByDifficulty(Difficulty diff);
    List<Tour> findByTourPackageCode(String code);
}