package com.beadando.beadando.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.beadando.beadando.entity.Car;
import com.beadando.beadando.entity.Rent;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class CarDAOImpl implements CarDAO {

    private EntityManager entityManager;

    public CarDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Car> getAllCars() {
        TypedQuery<Car> query = entityManager
                .createQuery("FROM Car", Car.class);

        List<Car> result = query.getResultList();

        return result;
    }

    @Override
    public void rentACar(String username, int carId) {
        Rent rent = new Rent();
        rent.setUsername(username);
        rent.setCar_id(carId);
        entityManager.persist(rent);
    }

    @Override
    public List<Car> findMyCars(String username) {
        TypedQuery<Car> query = entityManager.createQuery(
                "SELECT c FROM Car c WHERE c.id IN (SELECT r.car_id FROM Rent r WHERE r.username = :username)",
                Car.class);

        query.setParameter("username", username);
        List<Car> cars = query.getResultList();
        return cars;
    }

    @Override
    public void returnCar(String username, int carId) {
        TypedQuery<Rent> query = entityManager
                .createQuery("SELECT r FROM Rent r WHERE r.car_id = :carId AND r.username = :username", Rent.class);
        query.setParameter("carId", carId);
        query.setParameter("username", username);
        List<Rent> rents = query.getResultList();
        if (rents.isEmpty()) {
            throw new RuntimeException("Nem található foglalás!");
        }

        entityManager.remove(rents.get(0));

    }

    @Override
    public List<Car> getAvailableCars() {
        TypedQuery<Car> query = entityManager
                .createQuery("SELECT c FROM Car c WHERE c.id NOT IN(SELECT r.car_id FROM Rent r)", Car.class);

        List<Car> result = query.getResultList();

        return result;
    }

    @Override
    public Car findById(int id) {
        TypedQuery<Car> query = entityManager.createQuery("FROM Car c WHERE c.id = :carId", Car.class);
        query.setParameter("carId", id);

        Car car = query.getSingleResult();
        return car;
    }

    @Override
    public void updateCar(Car car) {
        entityManager.merge(car);
    }

    @Override
    public void deleteCar(int id) {
        Car managed = entityManager.find(Car.class, id);
        if (managed != null) {
            entityManager.remove(managed);
        }
    }

    @Override
    public void addCar(Car car) {
        entityManager.persist(car);
    }

}