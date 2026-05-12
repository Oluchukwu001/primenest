package com.example.primenest.facility;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.primenest.apartment.Apartment;
import com.example.primenest.apartment.ApartmentService;
import com.example.primenest.exceptions.BadRequestException;
import com.example.primenest.utils.ServiceUtil;
import com.example.primenest.utils.ValidationUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FacilityService {
    private final FacilityRepository facilityRepository;
    private final ApartmentService apartmentService;

    public Facility createFacility(FacilityRequestDTO request) {

        validateFacility(request);

        validateDuplicateFacility(request.apartmentId(), request.faciltyType());

        Apartment apartment = apartmentService.getApartmentById(request.apartmentId());

        Facility facility = new Facility();
        facility.setQuantity(request.quantity());
        facility.setApartment(apartment);
        facility.setFaciltyType(request.faciltyType());
        facility.setApartment(apartment);
        return facilityRepository.save(facility);
    }

    public List<Facility> batchFacilities(List<FacilityRequestDTO> requests) {

        ValidationUtil.requireNonNull(requests, "Facility requests cannot be null");

        Set<String> seen = new HashSet<>();

        List<Facility> facilities = requests.stream()
                .map(request -> {

                    validateFacility(request);

                    String key = request.apartmentId()
                            + "-"
                            + request.faciltyType();

                    if (!seen.add(key)) {
                        throw new BadRequestException("Duplicate facility in request: " + request.faciltyType());
                    }

                    validateDuplicateFacility(request.apartmentId(), request.faciltyType());

                    Apartment apartment = apartmentService.getApartmentById(request.apartmentId());

                    Facility facility = new Facility();

                    facility.setFaciltyType(request.faciltyType());

                    facility.setQuantity(request.quantity());

                    facility.setApartment(apartment);

                    return facility;
                })
                .toList();

        return facilityRepository.saveAll(facilities);
    }

    public Facility updateFacility(Long id, FacilityRequestDTO request) {

        validateUpdateFacility(id);

        Facility facility = ServiceUtil.findOrThrow(facilityRepository, id, "Facility");

        Long apartmentId = Optional
                .ofNullable(request.apartmentId())
                .orElse(facility.getApartment().getId());

        FacilityType facilityType = Optional
                .ofNullable(request.faciltyType())
                .orElse(facility.getFaciltyType());

        Optional<Facility> existingFacility = facilityRepository.findByApartmentIdAndFaciltyType(
                apartmentId,
                facilityType);
        if (existingFacility.isPresent() &&!existingFacility.get().getId().equals(id)) {
            throw new BadRequestException(
                    "Facility already exists in this apartment");
        }

        Apartment apartment = apartmentService.getApartmentById(apartmentId);

        ServiceUtil.setIfPresent(request.faciltyType(), facility::setFaciltyType);

        ServiceUtil.setIfPresent(request.quantity(), facility::setQuantity);

        facility.setApartment(apartment);

        return facilityRepository.save(facility);
    }

    public void deleteFacilityById(Long id) {
        ServiceUtil.softDelete(facilityRepository, id, "Facility");
    }

    public Facility getFacilityById(Long id) {
        return ServiceUtil.findOrThrow(facilityRepository, id, "Faciity");

    }

    public List<Facility> getAllFacility() {
        return facilityRepository.findAll();
    }

    private void validateUpdateFacility(Long id) {
        ValidationUtil.requirePositive(id, "Id must be positive");
    }

    private void validateFacility(FacilityRequestDTO request) {
        ValidationUtil.requireNonNull(request, "Request can't be null");
        ValidationUtil.requireNonNull(request.faciltyType(), "Facility is required");
        ValidationUtil.requirePositive(request.quantity(), "Quantity must be positive");
        ValidationUtil.requireNonNegative(request.apartmentId(), "Apartment id must not be negative");
    }

    private void validateDuplicateFacility(
            Long apartmentId,
            FacilityType facilityType) {

        boolean exists = facilityRepository
                .existsByApartmentIdAndFaciltyType(
                        apartmentId,
                        facilityType);

        if (exists) {
            throw new BadRequestException(
                    "Facility already exists in this apartment");
        }
    }

}
