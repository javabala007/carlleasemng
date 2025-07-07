package com.Trimble.cars.entity;

import org.aspectj.apache.bcel.generic.Type;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Car {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	 private String make;
	 private String model;
	 private String registrationNumber;
	 @Enumerated(EnumType.STRING)
	 private Status status;
	 @ManyToOne
	 private User owner;
	
	 public enum Status {
	        IDEAL, ON_LEASE, ON_SERVICE
	    }

}
