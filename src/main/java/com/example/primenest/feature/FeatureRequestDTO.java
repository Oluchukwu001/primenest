package com.example.primenest.feature;



public record FeatureRequestDTO(
    FeatureType featureType,
    Integer quantity,
    Boolean available,
    Long  roomId
) {
    
}
