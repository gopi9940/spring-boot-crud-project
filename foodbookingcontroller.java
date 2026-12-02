package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.foodbooking;
import com.example.demo.service.foodbookingservice;

@RestController
@RequestMapping("/order")
public class foodbookingcontroller {
@Autowired
private foodbookingservice ser;
@PostMapping("/add")
public foodbooking addfoodbooking(@RequestBody foodbooking food )
{
	return ser.createfoodbooking(food);
	
}
@GetMapping("/show")
public List<foodbooking>displayfoodbooking(){
	return ser.showAllfoodbooking();
}
@PutMapping("/update/{id}")
public foodbooking updatefoodbooking(
        @PathVariable int id,
        @RequestBody foodbooking food) {

    return ser.UpdataById(id, food);
}
@DeleteMapping("/deletefood/{id}")
public String removfood(@PathVariable int id)
{
	return "your foodbooking is delete ";
}
}
