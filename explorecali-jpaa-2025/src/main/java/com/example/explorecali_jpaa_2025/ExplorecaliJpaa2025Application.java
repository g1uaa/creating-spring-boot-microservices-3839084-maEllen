package com.example.explorecali_jpaa_2025;

import com.example.explorecali_jpaa_2025.business.TourPackageService;
import com.example.explorecali_jpaa_2025.business.TourService;
import com.example.explorecali_jpaa_2025.model.Difficulty;
import com.example.explorecali_jpaa_2025.model.Region;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * The main class ‘ExploreCaliJpaApplication  has main method – the app starting point. She made changes to that class a
 * nd added @Autowired to inject tourPkg & tours services’ beans. We don’t need to scan pkgs to tell Spring where to
 * locate these beans – spring uses the folder where the ‘spring boot application’ (or its annotation) is declared
 * which is the pkg ‘com.example.explorecalippa’ that’s where it’ll start scanning
 * The main method doesn’t have access to these services as its static and is at class scope, not object scope.
 * What we could do is have the ‘ExplorecaliJpaApplication’ implement CommandLineRunner interface
 * and we implement the run().
 */

@SpringBootApplication
public class ExplorecaliJpaa2025Application implements CommandLineRunner {
    private final String TOUR_IMPORT_FILE = "ExploreCalifornia.json";

    //inject the services in the main class so they can be called and insert data into our H2 in-memory db
    @Autowired
    private TourPackageService tourPackageService;

    @Autowired
    private TourService tourService;

	public static void main(String[] args) {
		SpringApplication.run(ExplorecaliJpaa2025Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        createTourAllPackages();
        System.out.println("Persisted Packages = " + tourPackageService.total());
        createToursFromFile(TOUR_IMPORT_FILE);
        System.out.println("Persisted Tours = " + tourService.total());
        /********* CHALLENGES **********/
        System.out.println("\n\nlookup by - Easy Tours");
        tourService.lookupByDifficulty(Difficulty.Easy).forEach(System.out::println);

        System.out.println("\n\nlookup by - Backpack Cali Tours");
        tourService.lookupByPackage("BC").forEach(System.out::println);
    }

    /**
     * Initialize all the known tour packages
     */
    private void createTourAllPackages() {
        tourPackageService.createTourPackage("BC", "Backpack Cal");
        tourPackageService.createTourPackage("CC", "California Calm");
        tourPackageService.createTourPackage("CH", "California Hot springs");
        tourPackageService.createTourPackage("CY", "Cycle California");
        tourPackageService.createTourPackage("DS", "From Desert to Sea");
        tourPackageService.createTourPackage("KC", "Kids California");
        tourPackageService.createTourPackage("NW", "Nature Watch");
        tourPackageService.createTourPackage("SC", "Snowboard Cali");
        tourPackageService.createTourPackage("TC", "Taste of California");
    }


    /**
     * Create tour entities from an external file
     * call on record 'TourFromFile' to read Json file and return a list of <TourFromFile> objects. Call forEach
     *  and create a tour MO in H2 db
     */
    private void createToursFromFile(String fileToImport) throws IOException {
        TourFromFile.read(fileToImport).forEach(t ->
                tourService.createTour(
                        t.packageName(),
                        t.title(),
                        t.description(),
                        t.blurb(),
                        t.price(),
                        t.length(),
                        t.bullets(),
                        t.keywords(),
                        Difficulty.valueOf(t.difficulty()),
                        Region.findByLabel(t.region())
                )
        );
    }

    /*
     * Helper to import ExploreCali.json
     */
    record TourFromFile(String packageName, String title, String description,
                        String blurb, Integer price, String length, String bullets,
                        String keywords, String difficulty, String region) {
        static List<TourFromFile> read(String fileToImport) throws IOException {
            return new ObjectMapper().readValue(new File(fileToImport),
                    new TypeReference<List<TourFromFile>>() {}
                    );
        }
    }

}
