package com.siddu.restaurentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siddu.restaurentservice.model.FoodItems;
import com.siddu.restaurentservice.service.FoodItemsService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("FoodItems")
public class FoodItemsController {
	@Autowired
	FoodItemsService foodItemsService;
	
	@PostMapping("/crfooditems")
	public FoodItems createFoodItems(@RequestBody FoodItems foodItems) {
		return foodItemsService.createFoodItems(foodItems);
	}
	
	@GetMapping("/getAll")
	public List<FoodItems> getAllFoodItems(){
		return foodItemsService.getAllFoodItems();
		
	}
	
	@GetMapping("getAllById/{id}")
	public FoodItems getFoodItemsById(@PathVariable Integer id) {
		return foodItemsService.getItemById(id);
		
	}
	
	@PutMapping("/update/{id}")
	public FoodItems update(@RequestBody FoodItems foodItems,@PathVariable Integer id) {
		return foodItemsService.updateById(id, foodItems);
	}
	
	@DeleteMapping("/delete/{id}")
		public String deletById(@PathVariable Integer id) {
			foodItemsService.deleteById(id);
			return "food item is deleted successfully with id:"+id;
		}
	}

