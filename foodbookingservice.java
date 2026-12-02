package com.example.demo.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.foodbooking;
import com.example.demo.repo.foodbookingrepo;


@Service
public class foodbookingservice implements foodbookingserviceinterface{
	@Autowired
	private foodbookingrepo repo;

	@Override
	public foodbooking createfoodbooking(foodbooking food) {
		// TODO Auto-generated method stub
		food.setId(null);
		
		return repo.save(food);
	}

	@Override
	public List<foodbooking> showAllfoodbooking() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public foodbooking showByID(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}
   
	@Override
	public foodbooking UpdataById(int id, foodbooking food) {

	    foodbooking fo = repo.findById(id).orElse(null);

	    if (fo == null) {
	        return null;
	    }

	    fo.setNameofcustomr(food.getNameofcustomr());
	    fo.setFoodname(food.getFoodname());
	    fo.setQuantityfofood(food.getQuantityfofood());
	    fo.setPriceoffood(food.getPriceoffood());
	    fo.setLocationofcustomer(food.getLocationofcustomer());
	    fo.setNumberofcustomer(food.getNumberofcustomer());

	    return repo.save(fo);
	}

	@Override
	public void deletefoodbooking(int id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);;
		
	}

	@Override
	public foodbooking UpdataById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}