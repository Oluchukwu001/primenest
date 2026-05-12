package com.example.primenest.apartmentImage;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;




@Mapper(componentModel = "spring")
public interface ApartmentImageMapper {
    @Mapping(source = "apartment.id",target = "apartmentId")
    ApartmentImageResponseDTO toResponseDTO(ApartmentImage image);

   List<ApartmentImageResponseDTO> toResponseDTOs(List<ApartmentImage> images);

}
