package com.example.primenest.apartmentImage;

public record ApartmentImageResponseDTO(
    Long id,
    String imageUrl,
    String name,
    Long apartmentId
) {
} 