package com.example.primenest.feature;

public record FeatureResponseDTO(
        Long id,
        FeatureType featureType,
        Integer quantity,
        Boolean available,
        Long roomId
    ) {

}
