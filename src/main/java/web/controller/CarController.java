package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.Car;
import web.service.CarService;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String showCars(@RequestParam(value = "count", required = false) Integer count, Model model) {

        List<Car> cars = new ArrayList<>();
        cars.add(new Car("Toyota", "Camri", 2020));
        cars.add(new Car("BMW", "X5", 2019));
        cars.add(new Car("Audi", "R8", 2021));
        cars.add(new Car("Mercedes", "AMG", 2018));
        cars.add(new Car("Tesla", "Model 3", 2022));

        List<Car> carsToShow = carService.getCars(cars, count == null ? cars.size() : count);

        model.addAttribute("cars", carsToShow);

        return "car";
    }
}