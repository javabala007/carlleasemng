package com.Trimble.cars.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Trimble.cars.entity.Car;
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

}
