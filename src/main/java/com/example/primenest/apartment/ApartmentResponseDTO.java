package com.example.primenest.apartment;

import java.math.BigDecimal;
import java.util.List;

import com.example.primenest.address.AddressResponseDTO;
import com.example.primenest.apartmentImage.ApartmentImageResponseDTO;
import com.example.primenest.facility.FacilityResponseDTO;
import com.example.primenest.landmark.LandmarkResponseDTO;
import com.example.primenest.room.RoomResponseDTO;

public record ApartmentResponseDTO(
        Long id,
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
        String policy,
        AddressResponseDTO address,
        List<RoomResponseDTO> rooms,
        List<FacilityResponseDTO> facilities,
        List<LandmarkResponseDTO> landmarks,
        List<ApartmentImageResponseDTO> images

) {

}
