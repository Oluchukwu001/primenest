package com.example.primenest.apartmentImage;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.primenest.apartment.Apartment;
import com.example.primenest.apartment.ApartmentRepository;
import com.example.primenest.utils.ServiceUtil;
import com.example.primenest.utils.ValidationUtil;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApartmentImageService {

    private final ApartmentRepository apartmentRepository;
    private final ApartmentImageRepository apartmentImageRepository;

    // -------------------------------------------------------------------------
    // CREATE
    // -------------------------------------------------------------------------
    @Transactional
    public ApartmentImage createApartmentImage(
            ApartmentImageRequestDTO request) {

        apartmentImageValidation(request);

        Apartment apartment = ServiceUtil.findOrThrow(apartmentRepository,request.apartmentId(),"Apartment");

        ApartmentImage apartmentImage = new ApartmentImage();

        apartmentImage.setImageUrl(request.imageUrl());
        apartmentImage.setName(request.name());
        apartmentImage.setApartment(apartment);

        return apartmentImageRepository.save(apartmentImage);
    }

    // -------------------------------------------------------------------------
    // UPDATE
    // -------------------------------------------------------------------------
    @Transactional
    public ApartmentImage updateApartmentImage(
            Long id,
            ApartmentImageRequestDTO request) {

        ValidationUtil.requirePositive(id, "Id must be positive");

        ApartmentImage apartmentImage = ServiceUtil.findOrThrow(
                apartmentImageRepository,
                id,
                "Apartment image");

        // update imageUrl only if present
        ServiceUtil.setIfPresent(
                request.imageUrl(),
                apartmentImage::setImageUrl);

        // update name only if present
        ServiceUtil.setIfPresent(
                request.name(),
                apartmentImage::setName);

        // update apartment only if present
        if (request.apartmentId() != null) {

            Apartment apartment = ServiceUtil.findOrThrow(apartmentRepository, request.apartmentId(), "Apartment");

            apartmentImage.setApartment(apartment);
        }

        return apartmentImageRepository.save(apartmentImage);
    }

    // -------------------------------------------------------------------------
    // DELETE
    // -------------------------------------------------------------------------
    @Transactional
    public void deleteApartmentImageById(Long id) {

        ApartmentImage apartmentImage = ServiceUtil.findOrThrow(
                apartmentImageRepository,
                id,
                "Apartment image");

        apartmentImageRepository.delete(apartmentImage);
    }

    // -------------------------------------------------------------------------
    // GET ONE
    // -------------------------------------------------------------------------

    public ApartmentImage getApartmentImageById(Long id) {

        return ServiceUtil.findOrThrow(
                apartmentImageRepository,
                id,
                "Apartment image");
    }

    // -------------------------------------------------------------------------
    // GET ALL
    // -------------------------------------------------------------------------

    public List<ApartmentImage> getAllApartmentImages() {
        return apartmentImageRepository.findAll();
    }

    // -------------------------------------------------------------------------
    // VALIDATION
    // -------------------------------------------------------------------------

    private void apartmentImageValidation(
            ApartmentImageRequestDTO request) {

        ValidationUtil.requireNonNull(
                request,
                "Request can't be empty");

        ValidationUtil.requireNonBlank(
                request.imageUrl(),
                "Image url required");

        ValidationUtil.requireNonBlank(
                request.name(),
                "Name is required");

        ValidationUtil.requirePositive(
                request.apartmentId(),
                "Apartment ID must be positive");
    }
}