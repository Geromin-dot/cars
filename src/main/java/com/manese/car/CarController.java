package com.manese.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller // This means that this class is a Controller
@RequestMapping(path="/manese") // This means URL's start with /demo (after Application path)

public class CarController {
    @Autowired

    private CarRepository carRepository;

    @PostMapping(path="/cars") // Map ONLY POST Requests
    public @ResponseBody Car addNewCar (
            @RequestParam String brand,
            @RequestParam String model,
            @RequestParam String body,
            @RequestParam String price) {
        // @ResponseBody means the returned String is the response, not a view name
        // @RequestParam means it is a parameter from the GET or POST request

        Car car = new Car();
        car.setBrand(brand);
        car.setModel(model);
        car.setBody(body);
        car.setPrice(price);
        return carRepository.save(car);
    }

    @GetMapping(path="/cars")
    public @ResponseBody Iterable<Car> getAllUsers() {
        // This returns a JSON or XML with the users
        return carRepository.findAll();
    }

    @PutMapping(path="/cars/{id}")
    public @ResponseBody String editCar(
            @PathVariable Integer id,
            @RequestParam String brand,
            @RequestParam String model,
            @RequestParam String body,
            @RequestParam String price) {

        Optional<Car> carOptional = carRepository.findById(id);
        if (carOptional.isPresent()) {
            Car car = carOptional.get();
            car.setBrand(brand);
            car.setModel(model);
            car.setBody(body);
            car.setPrice(price);
            carRepository.save(car);
            return String.format("Car with id %d updated.", id);
        } else {
            return "Car not found";
        }
    }


    @GetMapping("/cars/{id}")
    public @ResponseBody Optional<Car> getCarById(@PathVariable Integer id) {
        // This returns a JSON or XML with the users
        return carRepository.findById(id);
    }

    @DeleteMapping("/cars/{id}")
    public @ResponseBody String deleteCarById(@PathVariable Integer id) {
        // This returns a JSON or XML with the users
        carRepository.deleteById(id);
        return String.format("Car with id %d deleted.", id);
    }

}





















