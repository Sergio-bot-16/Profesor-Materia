package com.example.conbd.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import lombok.Data;

@Data
@Entity
@Table(name = "classroom")
public class Classroom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "room_number", length = 10)
    private String room_number;

    @Column(name = "building", length = 50)
    private String building;

    @Column(name = "capacity" )
    private int capacity;


}

