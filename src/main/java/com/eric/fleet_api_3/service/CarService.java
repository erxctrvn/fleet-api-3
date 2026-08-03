package com.eric.fleet_api_3.service;
import com.eric.fleet_api_3.model.Car;
import com.eric.fleet_api_3.dto.CarRequest;

import java.util.List;

public interface CarService {
    Car getCar(Long id);

    Car addCar(CarRequest request);

    Car updateCar(Long id, CarRequest request);

    void deleteCar(Long id);

    List<Car> returnCars();


}
