package com.eric.fleet_api_3.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

//dto stands for data transfer object
//class whose only job is to carry data between two points.
//every object that JACKSON deseralizes needs a no arg constructor.
//this class is needed so that INTERNAL fields like id, tripcounter
//cannot be deserialized into anything at all. (exploit)
//IMPORTANT (LAYMENS TERM)
//With CarRequest t here is no getId() or getTripCounter() like
//car has. Those fields dont EXIST, nobody can accidentally call
//those methods because its not real.
public class CarRequest {
    @NotBlank
    private String make;
    @NotBlank
    private String model;
    @Min(1886)
    private int yearMade;
    @DecimalMin("0")
    @DecimalMax("100")
    private double fuelLevel;
    @Min(1)
    private int numSeats;

    //no arg constructor
    public CarRequest(){

    }


    public String getMake() {
        return this.make;
    }
    public void setMake(String carMake) {
        this.make = carMake;
    }
    public String getModel() {
        return this.model;
    }
    public void setModel(String carModel) {
        this.model = carModel;
    }
    public int getYearMade() {
        return yearMade;
    }
    public void setYearMade(int carYearMade) {
        this.yearMade = carYearMade;
    }
    public double getFuelLevel() {
        return this.fuelLevel;
    }
    public void setFuelLevel(double carFuelLevel) {
        this.fuelLevel = carFuelLevel;
    }
    public int getNumSeats() {
        return this.numSeats;
    }
    public void setNumSeats(int carNumSeats) {
        this.numSeats = carNumSeats;
    }


}
