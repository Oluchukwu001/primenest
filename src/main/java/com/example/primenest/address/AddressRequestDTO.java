package com.example.primenest.address;

public record AddressRequestDTO(
    String state,
    String street,
    String LGA,
    String city,
    String country,
    Long apartmentId
) {
    
}
