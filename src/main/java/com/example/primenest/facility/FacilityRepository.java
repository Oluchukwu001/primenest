package com.example.primenest.facility;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;



public interface FacilityRepository extends JpaRepository<Facility, Long> {

    boolean existsByApartmentIdAndFaciltyType(
            Long apartmentId,
            FacilityType faciltyType
    );

    Optional<Facility> findByApartmentIdAndFaciltyType(
            Long apartmentId,
            FacilityType faciltyType
    );
}