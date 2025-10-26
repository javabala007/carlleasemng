package com.Trimble.cars.dto;

import com.Trimble.cars.entity.Car.Status;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarDto {
	 private Long id;
	 private String make;
	 private String model;
	 private String registrationNumber;
	 private Status status;
	 private UserDtoHistory owner;
	
	

}
