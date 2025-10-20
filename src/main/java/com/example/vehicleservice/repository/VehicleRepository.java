package com.example.vehicleservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.vehicleservice.model.Vehicle;


@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // 1️⃣ Retrieve all vehicles by service year
    List<Vehicle> findByServiceYear(int serviceYear);

    // 2️⃣ Retrieve only vehicle type by serviceId
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Vehicle v WHERE v.serviceYear = :year")
    int deleteByServiceYear(@Param("year") int year);

}
