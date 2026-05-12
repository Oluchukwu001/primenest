package com.example.primenest.address;

public record AddressResponseDTO(
        Long id,
        String state,
        String street,
        String LGA,
        String country,
        Long apartmentId) {

}
