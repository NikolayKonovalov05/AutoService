package com.example.untitled.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table (name = "auto")
public class Auto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    private String brand;
    private String color;
    private String gosnumber;
    @OneToMany(mappedBy = "auto", cascade = CascadeType.PERSIST)
    @JsonIgnore
    private List<AutoPart> autoPart;

    @Override
    public String toString() {
        return "Auto{" +
                "gosnumber='" + gosnumber + '\'' +
                ", id=" + id +
                ", brand='" + brand + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
