package com.govor.forza_set_up.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "car")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String car;

    @Column(nullable = false)
    private String classCar;

    private String description;

    @Column(nullable = false)
    private String wheelDrive;
}
