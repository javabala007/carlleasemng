package com.Trimble.cars.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Trimble.cars.entity.Car;
import com.Trimble.cars.entity.Lease;
import com.Trimble.cars.entity.User;
import com.Trimble.cars.repository.CarRepository;
import com.Trimble.cars.repository.LeaseRepository;
@Service
public class LeaseService {
	@Autowired
	private LeaseRepository leaseRepo;
	@Autowired
	private CarRepository carRepo;
	
	  public Lease startLease(User customer,Car car) {
		  Lease lease = new Lease();
		    lease.setCar(car);
		    lease.setCustomer(customer);
		    lease.setStartDate(LocalDateTime.now());
		    lease.setEndDate(null);

		    car.setStatus(Car.Status.ON_LEASE);
		    carRepo.save(car);
		    
		    return leaseRepo.save(lease);
	  }
	  
	  public Lease endLease(String username,Long carId) {
		  Lease activeLease = leaseRepo.findByCarIdAndCustomerUsernameAndEndDateIsNull(carId, username)
		            .orElseThrow(() -> new RuntimeException("No active lease found for this car and user"));

		    activeLease.setEndDate(LocalDateTime.now());

		   
		    Car car = activeLease.getCar();
		    car.setStatus(Car.Status.IDEAL);

		    carRepo.save(car);
		return    leaseRepo.save(activeLease);
	  }

}
