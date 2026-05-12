package com.example.primenest.apartmentImage;

public record ApartmentImageRequestDTO(
    String imageUrl,
    String name,
    Long apartmentId
) {
    
}
