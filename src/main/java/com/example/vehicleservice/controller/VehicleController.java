package com.example.vehicleservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vehicleservice.model.Vehicle;
import com.example.vehicleservice.repository.VehicleRepository;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleRepository vehicleRepository;

    // 1️⃣ Retrieve all vehicles by year
    @GetMapping("/year/{year}")
    public List<Vehicle> getVehiclesByYear(@PathVariable int year) {
        return vehicleRepository.findByServiceYear(year);
    }

    // 2️⃣ Retrieve only vehicle type by service ID
    @GetMapping("/type/{id}")
    public String getVehicleTypeById(@PathVariable Long id) {
        return vehicleRepository.findVehicleTypeByServiceId(id);
    }

    // Retrieve vehicle by ID
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
    return vehicleRepository.findById(id)
            .map(vehicle -> ResponseEntity.ok(vehicle))
            .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/year/{year}")
    public ResponseEntity<String> deleteVehiclesByYear(@PathVariable int year) {
    try {
        long deletedCount = vehicleRepository.deleteByServiceYear(year);
        if (deletedCount == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No vehicles found for year " + year);
        }
        return ResponseEntity.ok("Deleted " + deletedCount + " vehicle(s) for year " + year);
    } catch (Exception e) {
        e.printStackTrace(); // <-- Add this to see full error
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error deleting vehicles: " + e.getMessage());
    }
}



    // ✅ Extra: add new vehicle (optional, to test data creation)
    @PostMapping("/add")
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    @PutMapping("/{id}")
public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicleDetails) {
    return vehicleRepository.findById(id)
            .map(vehicle -> {
                vehicle.setVehicleType(vehicleDetails.getVehicleType());
                vehicle.setServiceYear(vehicleDetails.getServiceYear());
                vehicle.setOwnerName(vehicleDetails.getOwnerName());
                vehicle.setServiceDetails(vehicleDetails.getServiceDetails());
                Vehicle updatedVehicle = vehicleRepository.save(vehicle);
                return ResponseEntity.ok(updatedVehicle);
            })
            .orElse(ResponseEntity.notFound().build());
}


}
