package com.beadando.beadando.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.beadando.beadando.dao.CarDAO;
import com.beadando.beadando.entity.Car;

import jakarta.transaction.Transactional;

@Service
public class CarServiceImpl implements CarService {

    private CarDAO carDAO;

    public CarServiceImpl(CarDAO carDAO){
        this.carDAO = carDAO;
    }

    @Override
    public List<Car> getAvailableCars() {
        List<Car> cars = carDAO.getAvailableCars();

        if(cars.isEmpty()){
            throw new RuntimeException("Nincsen található jármu!");
        }

        return cars;
    }


    @Override
    @Transactional
    public void rentACar(String username, int carId) {
        carDAO.rentACar(username, carId);
    }

    @Override
    public List<Car> findMyCars(String username) {
        List<Car> myCars = carDAO.findMyCars(username);
        return myCars;
    }

    @Override
    @Transactional
    public void returnCar(String username, int carId) {
        carDAO.returnCar(username, carId);
    }

    @Override
    public List<Car> findAllCars() {
        List<Car> allCars = carDAO.getAllCars();
        return allCars;
    }

    @Override
    public Car findById(int id) {
        return carDAO.findById(id);
    }

    @Override
    @Transactional
    public void updateCar(Car car) {
        carDAO.updateCar(car);
    }

    @Override
    @Transactional
    public void deleteCar(int id) {
        carDAO.deleteCar(id);
    }

    @Override
    @Transactional
    public void addCar(Car car) {
        carDAO.addCar(car);
    }

    
}
