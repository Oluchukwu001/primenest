package com.example.primenest.landmark;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface LandmarkRepository extends JpaRepository<LandMark,Long> {
    
}
