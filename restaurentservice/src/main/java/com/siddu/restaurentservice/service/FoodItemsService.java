package com.siddu.restaurentservice.service;

import java.util.List;

import com.siddu.restaurentservice.model.FoodItems;

public interface FoodItemsService {
	FoodItems createFoodItems(FoodItems fooditems);
	
	List<FoodItems> getAllFoodItems();
	
	FoodItems getItemById(Integer id);
	
	FoodItems updateById(Integer id,FoodItems foodItems);
	
	void deleteById(Integer id);
}
