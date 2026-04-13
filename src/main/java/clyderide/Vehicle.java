package clyderide;

import java.util.ArrayList;
import java.util.List;

public class Vehicle {

    private String make;
    private String model;
    private int vehicleClass;
    private int year;
    private List<Driver> drivers;

    public Vehicle(String make, String model, int vehicleClass, int year) {

        this.make = make;
        this.model = model;


        if (vehicleClass < 1 || vehicleClass > 10) {
            this.vehicleClass = 100; }
        else {
            this.vehicleClass = vehicleClass;
        }


        this.year = year;

        drivers = new ArrayList<>();
    }

    public int addDriver(Driver driver){
        drivers.add(driver);
        return drivers.size();
    }

    public boolean removeDriverByName(String name){

        int before = drivers.size();

        drivers.removeIf(d -> d.getName() == name);

        return drivers.size() < before;

    }

    public double driverExperience(){

        double max = 1;

        if (drivers.isEmpty()) {
            return 0;
        }

        for(Driver d : drivers){

            if(d.experienceScore() > max){
                max = d.experienceScore();
            }

        }

        return max;

    }

    public int vehicleRating(){
        return vehicleClass;
    }

}