package com.eric.fleet_api_3.repository;

import com.eric.fleet_api_3.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> id(Long id);
}