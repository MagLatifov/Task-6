package web.service;

import web.model.Car;

import java.util.List;

public interface CarService {
    List<Car> getAllCars();
    List<Car> getCars(String countCar);
    void addCar(Car car);
}
