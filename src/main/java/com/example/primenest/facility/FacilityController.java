package com.example.primenest.facility;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/facilities")
@RequiredArgsConstructor
public class FacilityController {

    private final FacilityService facilityService;
    private final FacilityMapper facilityMapper;

    @PostMapping
    public ResponseEntity<FacilityResponseDTO> createFacility(
            @RequestBody FacilityRequestDTO request) {

        FacilityResponseDTO response = facilityMapper.toFacilityResponseDTO(
                facilityService.createFacility(request));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<FacilityResponseDTO>> batchFacilities(
            @RequestBody List<FacilityRequestDTO> requests) {

        List<FacilityResponseDTO> response = facilityService.batchFacilities(requests)
                .stream()
                .map(facilityMapper::toFacilityResponseDTO)
                .toList();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacilityResponseDTO> updateFacility(
            @PathVariable Long id,
            @RequestBody FacilityRequestDTO request) {

        FacilityResponseDTO response = facilityMapper.toFacilityResponseDTO(
                facilityService.updateFacility(id, request));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacilityResponseDTO> getFacilityById(
            @PathVariable Long id) {

        FacilityResponseDTO response = facilityMapper.toFacilityResponseDTO(
                facilityService.getFacilityById(id));

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<FacilityResponseDTO>> getAllFacilities() {

        List<FacilityResponseDTO> response = facilityService.getAllFacility()
                .stream()
                .map(facilityMapper::toFacilityResponseDTO)
                .toList();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFacility(
            @PathVariable Long id) {

        facilityService.deleteFacilityById(id);

        return ResponseEntity.noContent().build();
    }
}