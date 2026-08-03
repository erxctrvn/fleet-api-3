package com.eric.fleet_api_3.service;
import com.eric.fleet_api_3.dto.CarRequest;
import com.eric.fleet_api_3.model.Car;
import com.eric.fleet_api_3.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

/**
 * This class is created because controller was calling CarRepository directly
 * ,that means that all business logic lives inside controller. Its a problem because
 * controller code only runs when it receives a HTTP request, meaning any type of
 * batched jobs, scheduled tasks, or another service can't use that method logic.
 * Fix is to move business logic into a service layer sitting between controller and
 * the repository. Controller becomes purely for HTTP requests, and service layer
 * becomes purely for business logic (fetch, validate, apply, save, delete).
 */


@Service
public class CarServiceImpl implements CarService {
    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    //Long, Long id matches url {id} so Spring knows what URL maps
    //to what parameter.
    //findById is free method by Jpa.
    //orElseThrow is like handle the program gracefully for when
    //there is no object that exists instead of crashing
    //() -> new this is a lambda. Which tells exactly what exception to throw
    //if optional is empty. This now returns error 404 meaning not found,
    //instead of am error 500
    //200 with data when found, 404 when not.
    public Car getCar(Long id) {
        return carRepository.findById(id).
                orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found"));
    }

    @Override
    //JSON -> CarRequest via jackson -> five values from getters -> fed into Car constructor
    // -> brand new car object -> saved.
    public Car addCar(CarRequest request) {
        Car car = new Car(request.getMake(), request.getModel(), request.getYearMade(), request.getFuelLevel(), request.getNumSeats());
        return carRepository.save(car);
    }

    @Override
    //this id updating (fetch -> apply changes -> save).
    //question, why does this requestbody only give make, model,
    //year, fuellevel, numseats, and not ID or tripCount?
    //reason is because those are "internal", supplied by
    //the system and not who creates the object.
    public Car updateCar(Long id, CarRequest request) {
        Car existingCar = carRepository.findById(id).
                orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found"));
        existingCar.setMake(request.getMake());
        existingCar.setModel(request.getModel());
        existingCar.setYearMade(request.getYearMade());
        existingCar.setFuelLevel(request.getFuelLevel());
        existingCar.setNumSeats(request.getNumSeats());

        return carRepository.save(existingCar);
    }

    @Override
    //public void and not public Car because i'm not returning
    //anything, i'm deleting something.
    public void deleteCar(Long id) {
        if (carRepository.existsById(id)) {
            carRepository.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found");
        }

    }

    @Override
    //retrieves data without changing anything on server.
    //so gives the returnCars() method.
    //this is why it does not require a requestbody.
    public List<Car> returnCars() {
        return carRepository.findAll();
    }
}


