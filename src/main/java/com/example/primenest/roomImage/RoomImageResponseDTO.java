package com.example.primenest.roomImage;

public record RoomImageResponseDTO(
    Long id,
    String name,
    String imageUrl,
    Long roomId
) {
    
}
