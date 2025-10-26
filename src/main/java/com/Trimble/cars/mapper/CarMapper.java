package com.Trimble.cars.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.Trimble.cars.dto.CarDto;
import com.Trimble.cars.dto.UserDto;
import com.Trimble.cars.entity.Car;
import com.Trimble.cars.entity.Car.Status;
@Component
public class CarMapper {
	@Autowired
	private UserMapper usermapper;
	
	public Car carDtoToCat(CarDto cardto,Status status) {
		
		Car car=new Car();
		car.setMake(cardto.getMake());
		car.setModel(cardto.getModel());
		car.setRegistrationNumber(cardto.getRegistrationNumber());
		car.setStatus(status);
		car.setId(cardto.getId());
		
		
		return car;
	}
	
  public CarDto carToCarDto(Car car,Status status) {
		
		CarDto cardto=new CarDto();
		
		cardto.setMake(car.getMake());
		cardto.setModel(car.getModel());
		cardto.setRegistrationNumber(car.getRegistrationNumber());
		cardto.setStatus(status);
		cardto.setId(car.getId());
		return cardto;
	}
  
  public CarDto toCarDto(Car car) {
		
		CarDto cardto=new CarDto();
		
	
		
		cardto.setMake(car.getMake());
		cardto.setModel(car.getModel());
		cardto.setRegistrationNumber(car.getRegistrationNumber());
		cardto.setStatus(car.getStatus());
		cardto.setOwner(usermapper.toUserDto(car.getOwner()));
		
		cardto.setId(car.getId());
		return cardto;
	}
  

}
