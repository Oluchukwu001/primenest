package com.example.primenest.apartmentImage;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/apartment-images")
@RequiredArgsConstructor
public class ApartmentImageController {

    private final ApartmentImageService apartmentImageService;
    private final ApartmentImageMapper apartmentImageMapper;

    // CREATE
    @PostMapping
    public ResponseEntity<ApartmentImageResponseDTO> createApartmentImage(
            @RequestBody ApartmentImageRequestDTO request) {

        ApartmentImageResponseDTO response = apartmentImageMapper.toResponseDTO(
                apartmentImageService.createApartmentImage(request));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApartmentImageResponseDTO> getApartmentImageById(
            @PathVariable Long id) {

        ApartmentImage response = apartmentImageService.getApartmentImageById(id);

        return ResponseEntity.ok(
                apartmentImageMapper.toResponseDTO(response));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<ApartmentImageResponseDTO>> getAllApartmentImages() {

        List<ApartmentImage> images = apartmentImageService.getAllApartmentImages();

        return ResponseEntity.ok(
                apartmentImageMapper.toResponseDTOs(images));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApartmentImageResponseDTO> updateApartmentImage(
            @PathVariable Long id,
            @RequestBody ApartmentImageRequestDTO request) {

        ApartmentImage updated = apartmentImageService.updateApartmentImage(id, request);

        return ResponseEntity.ok(
                apartmentImageMapper.toResponseDTO(updated));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApartmentImage(@PathVariable Long id) {
        apartmentImageService.deleteApartmentImageById(id);
        return ResponseEntity.noContent().build();
    }
}