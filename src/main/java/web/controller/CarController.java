package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.Car;
import web.service.CarService;

@Controller
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping(value = "/cars")
    public String showCars(
            @RequestParam(value = "count", required = false) Integer count,
            ModelMap model
    ) {
        if (count == null) {
            count = carService.getAllCars().size();
        }
        model.addAttribute("cars", carService.getCars(count));
        return "cars";
    }

    @GetMapping(value = "/cars/add")
    public String showFormAddCar(ModelMap model) {
        model.addAttribute("nw_car", new Car(0L, "", "" ,0));
        return "add_cars";
    }

    @PostMapping(value = "/cars/add")
    public String addCar(@ModelAttribute("nw_car") Car car) {
        carService.addCar(car);
        return "redirect:/cars";
    }

}
