package com.eric.fleet_api_3.controller;

import com.eric.fleet_api_3.dto.CarRequest;
import com.eric.fleet_api_3.model.Car;
import com.eric.fleet_api_3.service.CarService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
//IMPORTANT, any Controller method only runs when HTTP request hits.
//No methods/rules/logic can be triggered unless there is a request.
//Anything else like scheduled tasks, CSV importer, etc.
@RestController
@CrossOrigin(origins = "http://localhost:63342/")
public class CarController {
    //Repository field via constructor parameter
    //Once constructor assigns carRepository final means
    //it can never be reassigned.
    private final CarService carService;

    //Constructor
    public CarController(CarService carService) {
        this.carService = carService;
    }

    //following CRUD
    //this is read (retrieve all or by id)
    @GetMapping("/cars") //get endpoint
    //retrieves data without changing anything on server.
    //so gives the returnCars() method.
    //this is why it does not require a requestbody.
    public List<Car> returnCars() {
        return carService.returnCars();
    }

    @GetMapping("/cars/{id}")
    //{id} is placeholder for example /cars/1
    //@PathVariable takes what matched {id} converts it to a
    //Long, Long id matches url {id} so Spring knows what URL maps
    //to what parameter.
    //findById is free method by Jpa.
    //orElseThrow is like handle the program gracefully for when
    //there is no object that exists instead of crashing
    //() -> new this is a lambda. Which tells exactly what exception to throw
    //if optional is empty. This now returns error 404 meaning not found,
    //instead of am error 500
    //200 with data when found, 404 when not.
    public Car getCarbyId(@PathVariable Long id) {
        return carService.getCar(id);
    }


    //following CRUD
    //this is Delete (removing rows)
    @DeleteMapping("/cars/{id}")
    //public void and not public Car because i'm not returning
    //anything, i'm deleting something.
    public void deleteCarbyId(@PathVariable Long id) {
        carService.deleteCar(id);
    }

    //following CRUD
    //this is Create (create new car)
    @PostMapping("/cars") //post endpoints
    //rewriting with carRequest as body

    public Car addCar(@Valid @RequestBody CarRequest request) {
        //requestbody takes raw JSON in request body and
        //deserializes it into Car (car/object).
        //so you don't have to manually parse.
        //changes server state/ creates a new record so it
        //requires a @RequestBody.

        //JSON -> CarRequest via jackson -> five values from getters -> fed into Car constructor
        // -> brand new car object -> saved.
        return carService.addCar(request);
    }

    //following CRUD
    //this id updating (fetch -> apply changes -> save).
    //question, why does this requestbody only give make, model,
    //year, fuellevel, numseats, and not ID or tripCount?
    //reason is because those are "internal", supplied by
    //the system and not who creates the object.
    @PutMapping("/cars/{id}")
    public Car updateCar(@PathVariable Long id, @Valid @RequestBody CarRequest request) {
        return carService.updateCar(id, request);
        //changed to request to prevent spoofed id and spoofed tripCounter.

    }
}
