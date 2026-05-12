package com.example.primenest.apartment;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/apartments")
public class ApartmentController {

        private final ApartmentService apartmentService;
        private final ApartmentMapper apartmentMapper;

        // =========================
        // CREATE APARTMENT
        // =========================

        @PostMapping
        public ResponseEntity<ApartmentResponseDTO> createApartment(
                        @RequestBody ApartmentRequestDTO request) {

                ApartmentResponseDTO responseDTO = apartmentMapper.toResponseDTO(
                                apartmentService.createApartment(request));

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(responseDTO);
        }

        // =========================
        // UPDATE APARTMENT
        // =========================

        @PutMapping("/{id}")
        public ResponseEntity<ApartmentResponseDTO> updateApartment(
                        @PathVariable Long id,
                        @RequestBody ApartmentRequestDTO request) {

                ApartmentResponseDTO responseDTO = apartmentMapper.toResponseDTO(
                                apartmentService.updateApartment(id, request));

                return ResponseEntity.ok(responseDTO);
        }

        // =========================
        // GET APARTMENT BY ID
        // =========================

        @GetMapping("/{id}")
        public ResponseEntity<ApartmentResponseDTO> getApartmentById(
                        @PathVariable Long id) {

                ApartmentResponseDTO responseDTO = apartmentMapper.toResponseDTO(
                                apartmentService.getApartmentById(id));

                return ResponseEntity.ok(responseDTO);
        }

        // =========================
        // GET ALL APARTMENTS
        // =========================

        @GetMapping
        public ResponseEntity<List<ApartmentResponseDTO>> getApartments() {

                List<ApartmentResponseDTO> response = apartmentService.apartments()
                                .stream()
                                .map(apartmentMapper::toResponseDTO)
                                .toList();

                return ResponseEntity.ok(response);
        }

        // =========================
        // DELETE APARTMENT
        // =========================

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteApartment(
                        @PathVariable Long id) {

                apartmentService.deleteApartment(id);

                return ResponseEntity.noContent().build();
        }

        // =========================
        // GET BY PROPERTY STATUS
        // =========================

        @GetMapping("/status/{status}")
        public ResponseEntity<List<ApartmentResponseDTO>> getByPropertyStatus(
                        @PathVariable PropertyStatus status) {

                List<ApartmentResponseDTO> response = apartmentService.getByPropertyStatus(status)
                                .stream()
                                .map(apartmentMapper::toResponseDTO)
                                .toList();

                return ResponseEntity.ok(response);
        }

        // =========================
        // GET BY LISTING TYPE
        // =========================

        @GetMapping("/listing/{listingType}")
        public ResponseEntity<List<ApartmentResponseDTO>> getByListingType(
                        @PathVariable ListingType listingType) {

                List<ApartmentResponseDTO> response = apartmentService.getByListingType(listingType)
                                .stream()
                                .map(apartmentMapper::toResponseDTO)
                                .toList();

                return ResponseEntity.ok(response);
        }

        // =========================
        // SEARCH APARTMENTS
        // =========================

        @GetMapping("/search")
        public ResponseEntity<List<ApartmentResponseDTO>> searchApartments(
                        @RequestParam String keyword) {

                List<ApartmentResponseDTO> response = apartmentService.searchApartments(keyword)
                                .stream()
                                .map(apartmentMapper::toResponseDTO)
                                .toList();

                return ResponseEntity.ok(response);
        }
}