package com.example.untitled.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table (name = "car")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "human_id")
    private User user;
    private String brand;
    private String vin;
    private String color;
    private String number;
    @OneToMany(mappedBy = "car", cascade = CascadeType.MERGE)
    private List<AutoPart> autoPart;

}
