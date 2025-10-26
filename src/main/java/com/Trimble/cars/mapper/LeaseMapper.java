package com.Trimble.cars.mapper;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.Trimble.cars.dto.LeaseDto;
import com.Trimble.cars.entity.Lease;
@Component
public class LeaseMapper {
	@Autowired
	private UserMapper usermappper;
	@Autowired
	private CarMapper carmapper;
	
	public LeaseDto toLeaseDTO(Lease lease) {
		LeaseDto dto = new LeaseDto();
        dto.setId(lease.getId());
        dto.setStartDate(lease.getStartDate());
        dto.setEndDate(lease.getEndDate());
        dto.setCustomer(usermappper.toUserDto(lease.getCustomer()));
        dto.setCar(carmapper.toCarDto(lease.getCar()));
        return dto;
    }
	
	public List<LeaseDto> toLeaseDTOList(List<Lease> leases) {
        return leases.stream()
                .map(this::toLeaseDTO)
                .toList();
    }

}
