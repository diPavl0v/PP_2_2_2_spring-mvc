package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = List.of(
            new Car("BMW",   "black", 3),
            new Car("Audi",  "white", 5),
            new Car("Tesla", "red",   3),
            new Car("BMW",   "blue",  7),
            new Car("Toyota","gray",  2)
    );

    @Override
    public List<Car> getAll() {
        return new ArrayList<>(cars);
    }

    @Override
    public List<Car> getCars(int count) {
        int n = Math.max(0, Math.min(count, cars.size())); // при count ≥ 5 вернёт все
        return new ArrayList<>(cars.subList(0, n));
    }
}
