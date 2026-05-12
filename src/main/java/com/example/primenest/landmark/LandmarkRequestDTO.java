package com.example.primenest.landmark;




public record LandmarkRequestDTO(
    String name,
    LandMarkType landmarkType,
    Double latitude,
    Double longitude,
    Long apartmentId
) {
    
}
