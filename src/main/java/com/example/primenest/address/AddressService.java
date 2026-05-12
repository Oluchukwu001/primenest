package com.example.primenest.address;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.primenest.apartment.Apartment;
import com.example.primenest.apartment.ApartmentService;
import com.example.primenest.utils.ServiceUtil;
import com.example.primenest.utils.ValidationUtil;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    
    private final ApartmentService apartmentService;
    @Transactional
    public Address creatAddress(AddressRequestDTO request){
        validateAddress(request);
        Apartment apartment = apartmentService.getApartmentById(request.apartmentId());
        Address address = new Address();
        address.setLGA(request.LGA());
        address.setState(request.state());
        address.setCity(request.city());
        address.setCountry(request.country());
        address.setStreet(request.street());
        address.setApartment(apartment);
        return addressRepository.save(address);
    }

    @Transactional
    public Address updateAddress(Long id,AddressRequestDTO request){
        ValidationUtil.requirePositive(id, "Address id must positive");
        ValidationUtil.requirePositive(request.apartmentId(), "Apartment id must positive");
        Apartment apartment = apartmentService.getApartmentById(request.apartmentId());
        Address address = ServiceUtil.findOrThrow(addressRepository, id, "Address");
        ServiceUtil.setIfPresent(request.LGA(), address::setLGA);
        ServiceUtil.setIfPresent(request.city(), address::setCity);
        ServiceUtil.setIfPresent(request.country(), address::setCountry);
        ServiceUtil.setIfPresent(request.state(), address::setState);
        ServiceUtil.setIfPresent(request.street(),address::setStreet);
        ServiceUtil.setIfPresent(apartment, address::setApartment);
        return addressRepository.save(address);
    }
    @Transactional
    public void deleteAddress(Long id){
        ServiceUtil.softDelete(addressRepository, id, "Address");
    }

    public Address getAddressById(Long id){
        return ServiceUtil.findOrThrow(addressRepository, id, "Address");
    }

    public List<Address> getAllAddress(){
        return addressRepository.findAll();
    }

    private void validateAddress(AddressRequestDTO request){
        ValidationUtil.requireNonNull(request, "Request can't be null");
        ValidationUtil.requireNonBlank(request.LGA(), "LGA required");
        ValidationUtil.requireNonBlank(request.city(), "City is required");
        ValidationUtil.requireNonBlank(request.country(), "Country is required");
        ValidationUtil.requireNonBlank(request.state(), "State is required");
        ValidationUtil.requireNonBlank(request.street(), "Street is required");
        ValidationUtil.requirePositive(request.apartmentId(), "Apartment id must be positive");
    }
}
