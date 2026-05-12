package com.example.primenest.landmark;

public record LandmarkResponseDTO(
    Long id,
    String name,
    LandMarkType landmarkType,
    Double latitude,
    Double longitude,
    Long apartmentId
) {
    
}
