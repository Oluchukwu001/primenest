package com.example.primenest.feature;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeatureRepository  extends JpaRepository<Feature,Long>{

    boolean existsByRoomIdAndFeatureType(Long roomId, FeatureType featureType);
    
}
