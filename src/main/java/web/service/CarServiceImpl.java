package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = new ArrayList<>();

    public CarServiceImpl() {
        cars.add(new Car(1L, "Audi", "Q7", 2016));
        cars.add(new Car(2L, "BMW 5", "e39 sedan", 1999));
        cars.add(new Car(3L, "Mercedes-Benz S", "W220", 2005));
        cars.add(new Car(4L, "Honda", "Accord 8", 2010));
        cars.add(new Car(5L, "Ford", "Kuga 2", 2015));
    }

    @Override
    public List<Car> getAllCars() {
        return cars;
    }

    @Override
    public List<Car> getCars(String countCar) {
       int count = 0;
       try {
           count = Integer.parseInt(countCar);
       } catch (NumberFormatException e) {
           count = cars.size();
       }
       if (count >= cars.size() || count <= 0) {
           count = cars.size();
        }
        return cars.subList(0, count);
    }

    @Override
    public void addCar(Car car) {
        cars.add(car);
    }
}