package com.example.primenest.room;

import java.math.BigDecimal;


public record RoomRequestDTO(
    Double sizeInSqm,
    RoomView view,
    RoomType roomType,
    BigDecimal price,
    Boolean available,
    Long apartmentId
) {
    
}
