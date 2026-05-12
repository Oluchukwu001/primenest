package com.example.primenest.facility;

public record FacilityResponseDTO(
    Long id,
    FacilityType faciltyType,
    Integer quantity,
    Long apartmentId
) {
}
