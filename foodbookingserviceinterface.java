package com.example.demo.service;

import java.util.List;

import com.example.demo.model.foodbooking;

public interface foodbookingserviceinterface {

	foodbooking createfoodbooking(foodbooking food);
	
	
	List<foodbooking>showAllfoodbooking();
	
	

	foodbooking showByID(int id);
	
	
	foodbooking UpdataById(int id);
	
    void deletefoodbooking(int id);


	foodbooking UpdataById(int id, foodbooking food);
}
