package com.example.primenest.apartment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;



import com.example.primenest.address.Address;
import com.example.primenest.apartmentImage.ApartmentImage;
import com.example.primenest.facility.Facility;
import com.example.primenest.landmark.LandMark;
import com.example.primenest.room.Room;
import com.example.primenest.utils.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "apartment")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Apartment extends BaseEntity{
    @NotBlank
    private String name;
    @NotBlank
    private String description;
    @Column(nullable = false)
    private Double sizeInSqm;
    @Column(nullable = false)
    private Integer numberOfFloors;
    private Boolean fenced=false;
    @Enumerated(EnumType.STRING)
    private PropertyStatus propertyStatus;
    @Column(nullable = false)
    private Integer numberOfBedrooms;
    @Column(nullable = false)
    private Integer numberOfBathrooms;
    @Column(nullable = false)
    private Integer numberOfToilets;
    @Column(nullable = false)
    private BigDecimal price;
    @Column(nullable = false)
    private Double longitude;
    @Column(nullable = false)
    private Double latitude;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ListingType listingType;
    @Lob
    @Column(nullable = false)
    private String policy;
    @OneToOne(mappedBy = "apartment",cascade = CascadeType.ALL,orphanRemoval = true)
    private Address address;
    @OneToMany(mappedBy = "apartment",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Room> rooms = new ArrayList<>();
    @OneToMany(mappedBy = "apartment",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Facility> facilities = new ArrayList<>();
    @OneToMany(mappedBy = "apartment",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<LandMark> landMarks = new ArrayList<>();
    @OneToMany(mappedBy = "apartment",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ApartmentImage> images = new ArrayList<>();
}
