package com.example.explorecali_jpaa_2025.repo;

import com.example.explorecali_jpaa_2025.model.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TourPackageRepository extends JpaRepository<TourPackage, String> {
    Optional<TourPackage> findByName(String s);

}
