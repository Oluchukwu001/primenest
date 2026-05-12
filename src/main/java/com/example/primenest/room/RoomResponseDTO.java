package com.example.primenest.room;

import java.math.BigDecimal;
import java.util.List;

import com.example.primenest.feature.FeatureResponseDTO;
import com.example.primenest.roomImage.RoomImage;

public record RoomResponseDTO(
    Long id,
    Double sizeInSqm,
    RoomView view,
    RoomType roomType,
    BigDecimal price,
    Boolean available,
    List<FeatureResponseDTO> featureResponseDTOs,
    List<RoomImage> images,
    Long apartmentId
) {
    
}
