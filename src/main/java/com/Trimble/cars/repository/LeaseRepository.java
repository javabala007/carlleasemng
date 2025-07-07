package com.Trimble.cars.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Trimble.cars.entity.Car;
import com.Trimble.cars.entity.Lease;
@Repository
public interface LeaseRepository extends JpaRepository<Lease, Long>{
 
	@Query("SELECT COUNT(l) FROM Lease l WHERE l.customer.username = :username AND l.endDate IS NULL")
	int countActiveLeases(@Param("username") String username);
	
	Optional<Lease> findByCarIdAndCustomerUsernameAndEndDateIsNull(Long carId, String username);
	
	List<Lease> findAllByCustomerUsername(String username);
	
	List<Lease> findAllByCar(Car car);



}
