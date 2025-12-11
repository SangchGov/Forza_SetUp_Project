package com.govor.forza_set_up.Repository;

import com.govor.forza_set_up.Model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarRepository extends JpaRepository<Car, Long> {
    Optional<Car> findByCar(String car);
}