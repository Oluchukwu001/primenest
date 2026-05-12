package com.example.primenest.facility;



import com.example.primenest.apartment.Apartment;
import com.example.primenest.utils.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"apartment_id", "facilty_type"}
        )
    }
)
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Facility extends BaseEntity {
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private FacilityType faciltyType;
    @Column(nullable = false)
    private Integer quantity;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;
}
