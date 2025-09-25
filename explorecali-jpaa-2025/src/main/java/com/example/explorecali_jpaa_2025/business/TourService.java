package com.example.explorecali_jpaa_2025.business;

import com.example.explorecali_jpaa_2025.model.Difficulty;
import com.example.explorecali_jpaa_2025.model.Region;
import com.example.explorecali_jpaa_2025.model.Tour;
import com.example.explorecali_jpaa_2025.model.TourPackage;
import com.example.explorecali_jpaa_2025.repo.TourPackageRepository;
import com.example.explorecali_jpaa_2025.repo.TourRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class TourService {
    private TourPackageRepository tourPackageRepository;
    private TourRepository tourRepository;

    public TourService(TourPackageRepository tourPackageRepository, TourRepository tourRepository) {
        this.tourPackageRepository = tourPackageRepository;
        this.tourRepository = tourRepository;
    }

    public Tour createTour(String tourPackageName, String title,
                           String description, String blurb, Integer price, String duration,
                           String bullets, String keywords, Difficulty difficulty, Region region) {

        // first see if a tour pkg exist, else use lambda to throw runtime exc
        TourPackage tourPackage = tourPackageRepository.findByName(tourPackageName).
                orElseThrow(() -> new RuntimeException("Tour Package not found for id: " + tourPackageName));

        return tourRepository.save(new Tour(title, description, blurb, price,
                duration, bullets, keywords, tourPackage, difficulty, region));
    }

    public List<Tour> lookupByDifficulty(Difficulty difficulty){
        return tourRepository.findByDifficulty(difficulty);
    }

    public List<Tour> lookupByPackage(String tourPackageCode) {
        return tourRepository.findByTourPackageCode(tourPackageCode);
    }

    public long total() {
        return tourRepository.count();
    }

}
