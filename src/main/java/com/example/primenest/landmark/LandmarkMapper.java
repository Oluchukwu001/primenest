package com.example.primenest.landmark;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LandmarkMapper {
    @Mapping(source = "apartment.id",target = "apartmentId")
    LandmarkResponseDTO toLandmarkResponseDTO(LandMark landMark);

    List<LandmarkResponseDTO> toLandmarkResponseDTOs(List<LandMark> landMarks);
    
}
