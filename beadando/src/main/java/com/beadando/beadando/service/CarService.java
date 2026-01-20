package com.beadando.beadando.service;

import java.util.List;

import com.beadando.beadando.entity.Car;

public interface CarService {
    List<Car> findAllCars();
    void rentACar(String username, int carId);
    List<Car> findMyCars(String username);
    void returnCar(String username, int carId);
    List<Car> getAvailableCars();
    Car findById(int id);
    void updateCar(Car car);
    void deleteCar(int id);
    void addCar(Car car);
}
