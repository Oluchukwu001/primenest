package com.example.primenest.feature;


import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FeatureMapper {
    @Mapping(source = "room.id",target = "roomId")
    FeatureResponseDTO toFeatureResponseDTO(Feature feature);

    List<FeatureResponseDTO> toFeatureResponseDTOs(List<Feature> features);
}
