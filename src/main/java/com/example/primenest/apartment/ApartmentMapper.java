package com.example.primenest.apartment;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.primenest.address.AddressMapper;
import com.example.primenest.apartmentImage.ApartmentImageMapper;
import com.example.primenest.facility.FacilityMapper;
import com.example.primenest.landmark.LandmarkMapper;
import com.example.primenest.room.RoomMapper;

@Mapper(componentModel = "spring", uses = {
                RoomMapper.class,
                FacilityMapper.class,
                LandmarkMapper.class,
                ApartmentImageMapper.class,
                AddressMapper.class
})
public interface ApartmentMapper {

        @Mapping(source ="rooms",target = "rooms" )
        @Mapping(source = "facilities", target = "facilities")
        @Mapping(source = "landMarks",target = "landmarks")
        @Mapping(source = "images",target = "images")
        @Mapping(source = "address",target = "address")

        ApartmentResponseDTO toResponseDTO(Apartment apartment);

        List<ApartmentResponseDTO> toResponseDTOs(List<Apartment> apartments);
}
