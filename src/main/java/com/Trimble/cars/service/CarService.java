package com.Trimble.cars.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Trimble.cars.dto.CarDto;
import com.Trimble.cars.entity.Car;
import com.Trimble.cars.repository.CarRepository;

@Service
public class CarService {
     @Autowired
	 private CarRepository carrepo;
     
     public Car enrollCar(Car car) {
    	 
    	 return carrepo.save(car);
     }
    public List<Car> leaseCars(){
    	
    return carrepo.findAll();
    
    }
     
   
}
