package com.example.primenest.address;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface AddressMapper {
    @Mapping(source = "apartment.id",target = "apartmentId")
    AddressResponseDTO addressResponseDTO(Address address);

    List<AddressResponseDTO> toAddressesDTO(List<Address> addresses);
}
