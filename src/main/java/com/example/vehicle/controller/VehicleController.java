package com.example.transport.controller;

import com.example.vehicle.entity.Vehicle;
import com.example.vehicle.repository.ServiceCategoryRepository;
import com.example.vehicle.repository.VehicleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {
    private final VehicleRepository vehicleRepo;
    private final ServiceCategoryRepository categoryRepo;

    public VehicleController(VehicleRepository vehicleRepo, ServiceCategoryRepository categoryRepo) {
        this.vehicleRepo = vehicleRepo;
        this.categoryRepo = categoryRepo;
    }

    @GetMapping
    public String list(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Vehicle> vehiclePage = vehicleRepo.findAll(PageRequest.of(page, 5));
        model.addAttribute("vehiclePage", vehiclePage);
        return "vehicle-list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("categories", categoryRepo.findAll());
        return "vehicle-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Vehicle vehicle,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file) throws IOException {
        if (result.hasErrors()) return "vehicle-form";

        if (!file.isEmpty()) {
            String filename = UUID.randomUUID() + "-" + file.getOriginalFilename();
            Path path = Paths.get("src/main/resources/static/uploads/" + filename);
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            vehicle.setVehicleImage(filename);
        }
        vehicleRepo.save(vehicle);
        return "redirect:/vehicles";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleRepo.findById(id).orElseThrow());
        model.addAttribute("categories", categoryRepo.findAll());
        return "vehicle-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        vehicleRepo.deleteById(id);
        return "redirect:/vehicles";
    }
}
