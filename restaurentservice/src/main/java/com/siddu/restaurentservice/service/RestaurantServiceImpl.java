package com.siddu.restaurentservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.siddu.restaurentservice.model.Restaurant;
import com.siddu.restaurentservice.repo.RestaurantRepo;

@Service
public class RestaurantServiceImpl implements RestaurantService{

	@Autowired
	RestaurantRepo restaurantRepo;
	
	@Override
	public Restaurant createRestaurant(Restaurant restaurant) {
		return restaurantRepo.save(restaurant);
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		return restaurantRepo.findAll();
	}

}
