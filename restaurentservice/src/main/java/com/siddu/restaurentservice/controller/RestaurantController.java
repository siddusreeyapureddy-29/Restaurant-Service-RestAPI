package com.siddu.restaurentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siddu.restaurentservice.model.Restaurant;
import com.siddu.restaurentservice.service.RestaurantService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/Restaurant")
public class RestaurantController {
	@Autowired
	RestaurantService restaurantService;
	
	@PostMapping("/crRes")
	public Restaurant createRestaurant(@RequestBody Restaurant restaurant) {
		return restaurantService.createRestaurant(restaurant);
		
	}
	
	@GetMapping("/getAllRest")
	public List<Restaurant> getAllRestaurant(){
		return restaurantService.getAllRestaurant();
		
	}

}
