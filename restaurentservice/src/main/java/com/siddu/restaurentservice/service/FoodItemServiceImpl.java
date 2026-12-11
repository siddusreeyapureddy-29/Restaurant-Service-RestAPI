package com.siddu.restaurentservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.siddu.restaurentservice.model.FoodItems;
import com.siddu.restaurentservice.repo.FoodItemsRepo;

@Service
public class FoodItemServiceImpl implements FoodItemsService{

	@Autowired
	FoodItemsRepo foodItemsRepo;
	
	@Override
	public FoodItems createFoodItems(FoodItems fooditems) {
		return foodItemsRepo.save(fooditems);
	}

	@Override
	public List<FoodItems> getAllFoodItems() {
		return foodItemsRepo.findAll();
	}

	@Override
	public FoodItems getItemById(Integer id) {
		return foodItemsRepo.findById(id).get();
		
	}

	@Override
	public FoodItems updateById(Integer id,FoodItems foodItems) {
		FoodItems FoodItemsByDB=getItemById(id);
		FoodItemsByDB.setName(foodItems.getName());
		FoodItemsByDB.setCategory(foodItems.getCategory());
		FoodItemsByDB.setFoodType(foodItems.getFoodType());
		FoodItemsByDB.setPrice(foodItems.getPrice());
		FoodItemsByDB.setRestaurant(foodItems.getRestaurant());
		return foodItemsRepo.save(FoodItemsByDB);
	}

	@Override
	public void deleteById(Integer id) {
		foodItemsRepo.deleteById(id);
		
		
	}

}
