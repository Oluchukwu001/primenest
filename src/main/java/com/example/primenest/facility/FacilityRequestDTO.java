package com.example.primenest.facility;



public record FacilityRequestDTO(
    FacilityType faciltyType,
    Integer quantity,
    Long apartmentId
) {
    
}
