package com.example.primenest.apartmentImage;

import com.example.primenest.apartment.Apartment;
import com.example.primenest.utils.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "apartment_image")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ApartmentImage extends BaseEntity {
    private String imageUrl;
    private String name;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id",nullable = false)
    private Apartment apartment;
}
