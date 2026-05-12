package com.example.primenest.roomImage;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoomImageMapper {
    @Mapping(source = "room.id",target = "roomId")
    
    RoomImageResponseDTO responseDTO(RoomImage image);

    List<RoomImageResponseDTO> roomImageResponseDTOs(List<RoomImage> images);
}
