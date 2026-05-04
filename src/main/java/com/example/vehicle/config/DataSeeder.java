package com.example.vehicle.config;

import com.example.vehicle.entity.ServiceCategory;
import com.example.vehicle.entity.Vehicle;
import com.example.vehicle.repository.ServiceCategoryRepository;
import com.example.vehicle.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired
    private ServiceCategoryRepository categoryRepo;
    @Autowired private VehicleRepository vehicleRepo;

    @Override
    public void run(String... args) {
        if (categoryRepo.count() == 0) {
            ServiceCategory bike = new ServiceCategory();
            bike.setName("Bike");
            bike.setBaseFare(5000.0);

            ServiceCategory car4 = new ServiceCategory();
            car4.setName("Car 4 seats");
            car4.setBaseFare(20000.0);

            ServiceCategory vip = new ServiceCategory();
            vip.setName("Plus/VIP");
            vip.setBaseFare(50000.0);

            categoryRepo.saveAll(List.of(bike, car4, vip));

            for (int i = 1; i <= 4; i++) {
                Vehicle v = new Vehicle();
                v.setLicensePlate("BIKE-" + i);
                v.setDriverName("Driver Bike " + i);
                v.setManufacturerYear(2020);
                v.setJoinDate(LocalDate.now());
                v.setIsActive(true);
                v.setCategory(bike);
                vehicleRepo.save(v);
            }

        }
    }
}
