package com.example.primenest.apartment;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.primenest.utils.ServiceUtil;
import com.example.primenest.utils.ValidationUtil;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApartmentService {
    private final ApartmentRepository apartmentRepository;

    @Transactional
    public Apartment createApartment(ApartmentRequestDTO request) {
        validateApartment(request);
        Apartment apartment = new Apartment();
        apartment.setName(request.name());
        apartment.setDescription(request.description());
        apartment.setFenced(request.fenced());
        apartment.setLatitude(request.latitude());
        apartment.setSizeInSqm(request.sizeInSqm());
        apartment.setLongitude(request.longitude());
        apartment.setPrice(request.price());
        apartment.setListingType(request.listingType());
        apartment.setNumberOfBathrooms(request.numberOfBathrooms());
        apartment.setNumberOfBedrooms(request.numberOfBedrooms());
        apartment.setNumberOfFloors(request.numberOfFloors());
        apartment.setNumberOfToilets(request.numberOfToilets());
        apartment.setPolicy(request.policy());
        apartment.setPropertyStatus(request.propertyStatus());
        return apartmentRepository.save(apartment);
    }

    @Transactional
    public Apartment updateApartment(Long apartmentId, ApartmentRequestDTO request) {
        validate(apartmentId);
        Apartment apartment = ServiceUtil.findOrThrow(apartmentRepository, apartmentId, "Apartment");
        ServiceUtil.setIfPresent(request.name(), apartment::setName);
        ServiceUtil.setIfPresent(request.description(), apartment::setDescription);
        ServiceUtil.setIfPresent(request.latitude(), apartment::setLatitude,v -> ValidationUtil.requireValidLatitude(v, "Invalid latitude"));
        ServiceUtil.setIfPresent(request.fenced(), apartment::setFenced);
        ServiceUtil.setIfPresent(request.listingType(), apartment::setListingType);
        ServiceUtil.setIfPresent(request.longitude(), apartment::setLongitude, v->ValidationUtil.requireValidLongitude(v, "Invalid longitude"));
        ServiceUtil.setIfPresent(request.numberOfBathrooms(), apartment::setNumberOfBathrooms,v->ValidationUtil.requirePositive(v, "Bathrooms must be positve"));
        ServiceUtil.setIfPresent(request.numberOfBedrooms(), apartment::setNumberOfBedrooms);
        ServiceUtil.setIfPresent(request.numberOfFloors(), apartment::setNumberOfFloors,v-> ValidationUtil.requireNonNegative(v, "Number of number of floor is not valid"));
        ServiceUtil.setIfPresent(request.numberOfToilets(), apartment::setNumberOfToilets,v->ValidationUtil.requireNonNegative(v, "Number of toilet is not valid"));
        ServiceUtil.setIfPresent(request.policy(), apartment::setPolicy);
        ServiceUtil.setIfPresent(request.price(),apartment::setPrice,price -> ValidationUtil.requireNonNegative(price,"Price can't be negative"));
        ServiceUtil.setIfPresent(request.propertyStatus(), apartment::setPropertyStatus);
        ServiceUtil.setIfPresent(request.sizeInSqm(), apartment::setSizeInSqm);
        return apartmentRepository.save(apartment);

    }

    @Transactional
    public void deleteApartment(Long id) {
       ServiceUtil.softDelete(apartmentRepository, id, "Apartment");
        
    }

    public Apartment getApartmentById(Long id) {
        return ServiceUtil.findOrThrow(apartmentRepository, id, "Apartment");
    }

    public List<Apartment> apartments() {
        return apartmentRepository.findAll();
    }

    public List<Apartment> getByPropertyStatus(PropertyStatus status) {

        return apartmentRepository.findByPropertyStatus(status);
    }

    public List<Apartment> getByListingType(
            ListingType listingType) {

        return apartmentRepository.findByListingType(listingType);
    }

    public List<Apartment> searchApartments(String keyword) {
        return apartmentRepository
                .findByNameContainingIgnoreCase(keyword);
    }

    private void validate(Long id) {
        ValidationUtil.requirePositive(id, "Id must be positive value");
    }

    private void validateApartment(ApartmentRequestDTO request) {
        ValidationUtil.requireNonBlank(request.description(), "Description is required");
        ValidationUtil.requireNonBlank(request.name(), "Name is required");
        ValidationUtil.requireNonNegative(request.sizeInSqm(), "Size must be positive value");
        ValidationUtil.requireNonNegative(request.numberOfBathrooms(), "Number of bathroom can't be negative value");
        ValidationUtil.requireNonNegative(request.numberOfBedrooms(), "Number of bedroom can't be negative value");
        ValidationUtil.requireNonNegative(request.numberOfFloors(), "Number of floor can't be negative value");
        ValidationUtil.requireNonNegative(request.numberOfToilets(), "Number of toilet can't be negative value");
        ValidationUtil.requireValidLatitude(request.latitude(), "Latitude can't be negative value");
        ValidationUtil.requireValidLongitude(request.longitude(), "Longitude can't be negative value");
        ValidationUtil.requireNonNegative(request.price(), "Price can't be negative value");
        ValidationUtil.requireNonNull(request.propertyStatus(), "Property status can't be negative value");
        ValidationUtil.requireNonNull(request.listingType(), "Listing type can't be negative value");
        ValidationUtil.requireNonBlank(request.policy(), "Policy is required");
    }

}
