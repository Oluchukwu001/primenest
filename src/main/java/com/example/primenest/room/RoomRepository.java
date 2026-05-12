package com.example.primenest.room;



import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    // Find all rooms belonging to an apartment
    List<Room> findByApartmentId(Long apartmentId);

    // Find rooms by room type
    List<Room> findByRoomType(RoomType roomType);

    // Find available rooms
    List<Room> findByAvailableTrue();

    // Find available rooms by apartment
    List<Room> findByApartmentIdAndAvailableTrue(Long apartmentId);

    // Find rooms by view
    List<Room> findByView(RoomView view);

    // Find rooms cheaper than a price
    List<Room> findByPriceLessThanEqual(BigDecimal price);

    // Find rooms with size greater than
    List<Room> findBySizeInSqmGreaterThanEqual(Double size);


    

    // Page<Room> findByApartmentId(Long apartmentId, Pageable pageable);

    // Page<Room> findByRoomType(RoomType roomType, Pageable pageable);

    // Page<Room> findByAvailableTrue(Pageable pageable);

}
