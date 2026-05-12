package com.example.primenest.address;


import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;
    private final AddressMapper addressMapper;

    // -------------------------------------------------------------------------
    // CREATE ADDRESS
    // -------------------------------------------------------------------------

    @PostMapping
    public ResponseEntity<AddressResponseDTO> createAddress(
            @RequestBody AddressRequestDTO request) {

        Address savedAddress =
                addressService.creatAddress(request);

        AddressResponseDTO response =
                addressMapper.addressResponseDTO(savedAddress);

        return ResponseEntity
                .created(
                        URI.create(
                                "/api/addresses/" + savedAddress.getId()))
                .body(response);
    }

    // -------------------------------------------------------------------------
    // UPDATE ADDRESS
    // -------------------------------------------------------------------------

    @PutMapping("/{id}")
    public ResponseEntity<AddressResponseDTO> updateAddress(
            @PathVariable Long id,
            @RequestBody AddressRequestDTO request) {

        Address updatedAddress =
                addressService.updateAddress(id, request);

        AddressResponseDTO response =
                addressMapper.addressResponseDTO(updatedAddress);

        return ResponseEntity.ok(response);
    }

    // -------------------------------------------------------------------------
    // DELETE ADDRESS
    // -------------------------------------------------------------------------

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable Long id) {

        addressService.deleteAddress(id);

        return ResponseEntity.noContent().build();
    }

    // -------------------------------------------------------------------------
    // GET ADDRESS BY ID
    // -------------------------------------------------------------------------

    @GetMapping("/{id}")
    public ResponseEntity<AddressResponseDTO> getAddressById(
            @PathVariable Long id) {

        Address address =
                addressService.getAddressById(id);

        AddressResponseDTO response =
                addressMapper.addressResponseDTO(address);

        return ResponseEntity.ok(response);
    }

    // -------------------------------------------------------------------------
    // GET ALL ADDRESSES
    // -------------------------------------------------------------------------

    @GetMapping
    public ResponseEntity<List<AddressResponseDTO>> getAllAddresses() {

        List<Address> addresses =
                addressService.getAllAddress();

        List<AddressResponseDTO> response =
                addresses.stream()
                        .map(addressMapper::addressResponseDTO)
                        .toList();

        return ResponseEntity.ok(response);
    }

    
}
