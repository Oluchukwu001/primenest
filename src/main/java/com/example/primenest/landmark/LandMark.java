package com.example.primenest.landmark;

import com.example.primenest.apartment.Apartment;
import com.example.primenest.utils.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "landmarks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LandMark extends BaseEntity {

    private String name;

    @Enumerated(EnumType.STRING)
    private LandMarkType landmarkType;

    // 📍 Coordinates
    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;
    @ManyToOne
    @JoinColumn(name = "apartment_landmark_id",nullable = false)
    private Apartment apartment;
}