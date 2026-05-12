package com.example.primenest.apartment;

import java.math.BigDecimal;

import jakarta.persistence.Lob;




public record ApartmentRequestDTO(
    String name,
    String description,
    Double sizeInSqm,
    Integer numberOfFloors,
    Boolean fenced,
    PropertyStatus propertyStatus,
    Integer numberOfBedrooms,
    Integer numberOfBathrooms,
    Integer numberOfToilets,
    BigDecimal price,
    Double longitude,
    Double latitude,
    ListingType listingType,
    @Lob
    String policy
) {
    
}
