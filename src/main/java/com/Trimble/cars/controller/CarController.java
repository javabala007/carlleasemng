package com.Trimble.cars.controller;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Trimble.cars.entity.Car;
import com.Trimble.cars.entity.Car.Status;
import com.Trimble.cars.entity.Lease;
import com.Trimble.cars.entity.User;
import com.Trimble.cars.entity.User.Role;
import com.Trimble.cars.mapper.CarMapper;
import com.Trimble.cars.mapper.LeaseMapper;
import com.Trimble.cars.mapper.UserMapper;
import com.Trimble.cars.repository.CarRepository;
import com.Trimble.cars.repository.LeaseRepository;
import com.Trimble.cars.repository.UserRepository;
import com.Trimble.cars.service.CarService;
import com.Trimble.cars.service.LeaseService;
import com.Trimble.cars.service.UserService;
import com.Trimble.cars.security.JwtUtil;
import com.Trimble.cars.dto.AuthResponse;
import com.Trimble.cars.dto.CarDto;
import com.Trimble.cars.dto.LeaseDto;
import com.Trimble.cars.dto.UserLoginRequest;
import com.Trimble.cars.dto.UserDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CarController {
    @Autowired
	private UserService userservice;
    @Autowired
    private UserMapper usermapper;
    @Autowired
    private CarMapper carmapper;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private CarRepository carRepo;
    @Autowired
    private LeaseRepository leaseRepo;
    @Autowired
    private CarService carService;
    @Autowired
    private LeaseService leaseService;
    @Autowired
    private LeaseMapper leasemapper;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtUtil jwtUtil;
	
	@PostMapping("/register-owner")
	public ResponseEntity<String> registerOwner(@RequestBody UserDto userdto) {
		User user=usermapper.userdtoToUsr(userdto,Role.OWNER);
		 
		userservice.registerOwner(user);
		return ResponseEntity.ok("Car Owner registered");
	}
	
	@PostMapping("/register-user")
	public ResponseEntity<String> registerUser(@RequestBody UserDto userdto) {
		User user=usermapper.userdtoToUsr(userdto,Role.CUSTOMER);
		userservice.registerUser(user);
		return ResponseEntity.ok("CUSTOMER registered");
	}
	
	@PostMapping("/register-admin")
	public ResponseEntity<String> registerAdmin(@RequestBody UserDto userdto) {
		User user=usermapper.userdtoToUsr(userdto,Role.ADMIN);
		userservice.registerUser(user);
		return ResponseEntity.ok("CUSTOMER registered");
	}
	
	 @PostMapping("/login")
	    public AuthResponse login(@Valid @RequestBody UserLoginRequest request) {
	        try {
	            authenticationManager.authenticate(
	                    new UsernamePasswordAuthenticationToken(
	                            request.getUsername(), request.getPassword()
	                    )
	            );
	        } catch (AuthenticationException e) {
	            throw new RuntimeException("Invalid username or password");
	        }
	        String token = jwtUtil.generateToken(request.getUsername());
	        return new AuthResponse(token);
	    }
	 
	 @PostMapping("/enroll")
	    public ResponseEntity<String> enrollCar(@RequestBody CarDto cardto, Principal principal) {
		 String username = principal.getName();

		   
		    User user = userRepo.findByUsername(username)
		        .orElseThrow(() -> new RuntimeException("User not found"));

		    
		    if (user.getRoles().contains(User.Role.CUSTOMER)) {
		        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Only owners can enroll cars");
		    }
		    
		    Car car=carmapper.carDtoToCat(cardto,Status.IDEAL);
		    car.setOwner(user);
		    car =carService.enrollCar(car);
	        
	        return ResponseEntity.ok("Car "+car.getRegistrationNumber() +" is Registered");
	    }
	 @GetMapping("/leasecars")
	 public List<CarDto> leaseCars(Principal principal){
		 
		 String username = principal.getName();
		 
		  User user = userRepo.findByUsername(username)
			        .orElseThrow(() -> new RuntimeException("User not found"));
		 
		 if (user.getRoles().contains(User.Role.OWNER)) {
		        throw new RuntimeException("Only cutomers can get list of lease cars"); 
		 }
		 
		 List<Car> cars=carService.leaseCars();
		 
		 List<CarDto> carsDto=new ArrayList<>();
		 
		 for(Car car:cars) {
			 if(car.getStatus().equals(Status.IDEAL)) {
				 carsDto.add(carmapper.carToCarDto(car, Status.IDEAL));
			 }
		 }
		 
		 return carsDto;
	 }
	 @GetMapping("/startlease/{carid}")
	 public ResponseEntity<String> startLease(@PathVariable("carid") Long carId,Principal principal){
		 
		  String username = principal.getName();
		  User user = userRepo.findByUsername(username)
			        .orElseThrow(() -> new RuntimeException("User not found"));
		  if (user.getRoles().contains(User.Role.OWNER)) {
			  throw new RuntimeException("Only customer can lease a car"); 
			  
		    }

		    int activeLeaseCount = leaseRepo.countActiveLeases(username);
		    if (activeLeaseCount >= 2) {
		        throw new RuntimeException("You cannot lease more than 2 cars at the same time.");
		    }

		    User customer = userRepo.findByUsername(username)
		        .orElseThrow(() -> new RuntimeException("User not found"));

		    Car car = carRepo.findById(carId)
		        .orElseThrow(() -> new RuntimeException("Car not found"));

		    if (car.getStatus() != Car.Status.IDEAL) {
		        throw new RuntimeException("Car is not available for lease.");
		    }
		    
		 Lease lease=   leaseService.startLease(customer,car);
		 
		 return ResponseEntity.ok("Lease Started from"+lease.getStartDate() );

	 }
	 
	 @GetMapping("/endlease/{carid}")
	 public ResponseEntity<String> endtLease(@PathVariable("carid") Long carId,Principal principal){
		 
		 String username = principal.getName();
		  User user = userRepo.findByUsername(username)
			        .orElseThrow(() -> new RuntimeException("User not found"));
		  if (user.getRoles().contains(User.Role.OWNER)) {
			  throw new AccessDeniedException("Only customer can end lease a car"); 
		    }
		 
		 

		    leaseService.endLease(username, carId);
		    
		   return ResponseEntity.ok("Lease ended successfully");

		 
	 }
	 @GetMapping("/lease/history")
	 public ResponseEntity<List<LeaseDto>> getUserLeaseHistory(Principal principal) {
		 String username = principal.getName();
		  User user = userRepo.findByUsername(username)
			        .orElseThrow(() -> new RuntimeException("User not found"));
		  if (user.getRoles().contains(User.Role.OWNER)) {
			  throw new AccessDeniedException("Only customers can access lease history");
		    }
	     List<Lease> leaseHistory = leaseRepo.findAllByCustomerUsername(username);
	     List<LeaseDto> response = leasemapper.toLeaseDTOList(leaseHistory);
	     return ResponseEntity.ok(response);
	 }
	 @GetMapping("/cars")
	 public ResponseEntity<List<Car>> getAllCars(Principal principal) {
		 String username = principal.getName();
		  User user = userRepo.findByUsername(username)
			        .orElseThrow(() -> new RuntimeException("User not found"));
		  if (user.getRoles().contains(User.Role.OWNER)) {
			  throw new AccessDeniedException("Only customers can access list of cars");
		    }
	     List<Car> cars = carRepo.findAll();
	     return ResponseEntity.ok(cars);
	 }
	 
	 @GetMapping("/owner/car/{id}")
	 public ResponseEntity<CarDto> getCarDetails(@PathVariable Long id, Principal principal) {
	     String username = principal.getName();
	     User owner = userRepo.findByUsername(username)
	             .orElseThrow(() -> new RuntimeException("Owner not found"));

	     Car car = carRepo.findById(id)
	             .orElseThrow(() -> new NoSuchElementException("Car not found"));
	
				  if (owner.getRoles().contains(User.Role.CUSTOMER)) {
			  throw new AccessDeniedException("Only Owner can access car status");
		    }

	     if (!car.getOwner().getId().equals(owner.getId())) {
	         return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
	     }

	     CarDto carDto = carmapper.toCarDto(car);
	     return ResponseEntity.ok(carDto);
	 }
	 
	 @GetMapping("/owner/car/{carId}/lease-history")
	 public ResponseEntity<List<LeaseDto>> getCarLeaseHistory(@PathVariable Long carId, Principal principal) {
	     String username = principal.getName();
	     User owner = userRepo.findByUsername(username)
	             .orElseThrow(() -> new RuntimeException("Owner not found"));
	     if (owner.getRoles().contains(User.Role.CUSTOMER)) {
			  throw new AccessDeniedException("Only Owner can access car lease history");
		    }

	     Car car = carRepo.findById(carId)
	             .orElseThrow(() -> new NoSuchElementException("Car not found"));

	     if (!car.getOwner().getId().equals(owner.getId())) {
	         return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
	     }

	     List<Lease> leases = leaseRepo.findAllByCar(car);
	     List<LeaseDto> response = leasemapper.toLeaseDTOList(leases);
	     return ResponseEntity.ok(response);
	 }

}
