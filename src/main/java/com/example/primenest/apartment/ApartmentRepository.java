package com.example.primenest.apartment;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApartmentRepository extends JpaRepository<Apartment, Long> {

        // 📍 Find by status
        List<Apartment> findByPropertyStatus(PropertyStatus propertyStatus);

        // 🏷️ Find by listing type (RENT / SALE)
        List<Apartment> findByListingType(ListingType listingType);

        // 💰 Price filters
        List<Apartment> findByPriceLessThanEqual(BigDecimal price);

        List<Apartment> findByPriceBetween(
                        BigDecimal minPrice,
                        BigDecimal maxPrice);

        // 🛏️ Room filters
        List<Apartment> findByNumberOfBedrooms(Integer bedrooms);

        List<Apartment> findByNumberOfBathrooms(Integer bathrooms);

        // 📐 Size filter
        List<Apartment> findBySizeInSqmGreaterThanEqual(Double size);

        // 📍 Location filters
        List<Apartment> findByAddress_City(String city);

        List<Apartment> findByAddress_State(String state);

        List<Apartment> findByAddress_Country(String country);

        // 🏠 Fenced apartments
        List<Apartment> findByFencedTrue();

        // 🔍 Search by name
        List<Apartment> findByNameContainingIgnoreCase(String keyword);

        // 📄 Pagination
        Page<Apartment> findAll(Pageable pageable);

        // 📄 Pagination + filters
        Page<Apartment> findByListingType(
                        ListingType listingType,
                        Pageable pageable);

        Page<Apartment> findByPropertyStatus(
                        PropertyStatus propertyStatus,
                        Pageable pageable);
}