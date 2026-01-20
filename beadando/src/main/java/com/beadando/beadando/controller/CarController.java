package com.beadando.beadando.controller;

import java.security.Principal;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.beadando.beadando.entity.Car;
import com.beadando.beadando.service.CarService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class CarController {
    private CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String getCarsPage(Model model) {
        List<Car> cars = carService.getAvailableCars();

        model.addAttribute("cars", cars);

        return "landing";
    }

    @GetMapping("/myrents")
    public String getMyRentsPage(Model model, Principal principal) {
        List<Car> cars = carService.findMyCars(principal.getName());
        model.addAttribute("cars", cars);
        return "myrents";
    }

    @GetMapping("/rent")
    public String getRentPage(Model model, @RequestParam("carId") int carId) {
        Car car = carService.findById(carId);
        model.addAttribute("car", car);
        return "rent";
    }

    @PostMapping("/rent")
    public String rentCar(@RequestParam("carId") int carId, Principal principal) {
        String username = principal.getName();
        carService.rentACar(username, carId);
        return "redirect:/myrents?rent=success";
    }

    @PostMapping("/return")
    public String returnCar(@RequestParam("carId") int carId, Principal principal) {
        String username = principal.getName();
        carService.returnCar(username, carId);
        return "redirect:/myrents?rent=returned";
    }

    @GetMapping("/managecars")
    public String getManageCarsPage(Model model) {
        List<Car> cars = carService.findAllCars();
        model.addAttribute("cars", cars);
        return "managecars";
    }

    @GetMapping("/editcar")
    public String getEditCarPage(@RequestParam int carId, Model model) {
        Car car = carService.findById(carId);
        model.addAttribute("car", car);

        return "editcar";
    }

    @PostMapping("/updatecar")
    public String updateCar(@ModelAttribute Car car) {
        carService.updateCar(car);
        return "redirect:/managecars?updated=success";
    }

    @PostMapping("/deletecar")
    public String deleteCar(@RequestParam int id) {
        carService.deleteCar(id);
        return "redirect:/managecars?deleted=success";
    }

    @GetMapping("/addcar")
    public String getAddCarPage(Model model) {
        Car car = new Car();
        model.addAttribute("car", car);
        return "addcar";
    }

    @PostMapping("/addcar")
    public String addCar(@ModelAttribute Car car,
            @RequestParam("carImage") MultipartFile file) {
        try {

            if (file != null && !file.isEmpty()) {
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
                String timestamp = now.format(formatter);
                String originalFilename = file.getOriginalFilename();
                String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
                String filename = timestamp + "_" + car.getModel() + fileExtension;

                Path uploadPath = Paths.get("uploads/images/").toAbsolutePath();
                Files.createDirectories(uploadPath);

                Path filePath = uploadPath.resolve(filename);
                Files.write(filePath, file.getBytes());

                car.setImage(filename);
            } else {
                System.out.println("No file uploaded or file is empty");
            }
        } catch (Exception e) {
            System.err.println("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }

        carService.addCar(car);
        return "redirect:/managecars?added=success";
    }

}
