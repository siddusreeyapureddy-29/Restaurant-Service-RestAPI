package com.siddu.restaurentservice.service;

import java.util.List;

import com.siddu.restaurentservice.model.Restaurant;

public interface RestaurantService {
	
	public abstract Restaurant createRestaurant(Restaurant restaurant);
	
	public abstract List<Restaurant> getAllRestaurant();

}
