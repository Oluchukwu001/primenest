package com.example.primenest.apartmentImage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ApartmentImageRepository extends JpaRepository<ApartmentImage,Long> {
    
}
