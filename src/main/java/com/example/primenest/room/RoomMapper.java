package com.example.primenest.room;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.primenest.feature.FeatureMapper;
import com.example.primenest.roomImage.RoomImageMapper;

@Mapper(componentModel = "spring",uses = {FeatureMapper.class,
    RoomImageMapper.class
}
)
public interface RoomMapper {
    @Mapping(source = "features", target = "featureResponseDTOs")
    @Mapping(source = "apartment.id",target = "apartmentId")
    @Mapping(source = "images",target = "images")
   
    RoomResponseDTO roomResponseDTO(Room room);
    
}
