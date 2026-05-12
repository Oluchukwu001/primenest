package com.example.primenest.facility;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "Spring")
public interface FacilityMapper {
    @Mapping(source = "apartment.id",target = "apartmentId")
    FacilityResponseDTO toFacilityResponseDTO(Facility facility);

    List<FacilityResponseDTO> toFacilityResponseDTOs(List<Facility> facilities);
}
