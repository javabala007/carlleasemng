package com.Trimble.cars.dto;

import java.time.LocalDateTime;

import com.Trimble.cars.entity.Lease;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaseDto {
	  private Long id;
	    private UserDtoHistory customer;
	    private CarDto car;
	    private LocalDateTime startDate;
	    private LocalDateTime endDate;
}

