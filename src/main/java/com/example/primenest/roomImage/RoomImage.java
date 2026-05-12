package com.example.primenest.roomImage;

import com.example.primenest.room.Room;
import com.example.primenest.utils.BaseEntity;


import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "room_image")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RoomImage extends BaseEntity{
    private String imageUrl;
    private String name;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id",nullable = false)
    private Room room;
}
