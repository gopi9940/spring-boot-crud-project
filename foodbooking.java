package com.example.demo.model;

import org.hibernate.annotations.DialectOverride.GeneratedColumn;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class foodbooking {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer id;
@Column
private String nameofcustomr;
@Column
private String foodname;
@Column
private Integer quantityfofood;
@Column
private Integer priceoffood;
@Column
private String  locationofcustomer;
@Column
private long numberofcustomer;
public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public String getNameofcustomr() {
	return nameofcustomr;
}
public void setNameofcustomr(String nameofcustomr) {
	this.nameofcustomr = nameofcustomr;
}
public String getFoodname() {
	return foodname;
}
public void setFoodname(String foodname) {
	this.foodname = foodname;
}
public Integer getQuantityfofood() {
	return quantityfofood;
}
public void setQuantityfofood(Integer quantityfofood) {
	this.quantityfofood = quantityfofood;
}
public Integer getPriceoffood() {
	return priceoffood;
}
public void setPriceoffood(Integer priceoffood) {
	this.priceoffood = priceoffood;
}
public String getLocationofcustomer() {
	return locationofcustomer;
}
public void setLocationofcustomer(String locationofcustomer) {
	this.locationofcustomer = locationofcustomer;
}
public long getNumberofcustomer() {
	return numberofcustomer;
}
public void setNumberofcustomer(long numberofcustomer) {
	this.numberofcustomer = numberofcustomer;
}
public foodbooking(Integer id, String nameofcustomr, String foodname, Integer quantityfofood, Integer priceoffood,
		String locationofcustomer, long numberofcustomer) {
	this.id = id;
	this.nameofcustomr = nameofcustomr;
	this.foodname = foodname;
	this.quantityfofood = quantityfofood;
	this.priceoffood = priceoffood;
	this.locationofcustomer = locationofcustomer;
	this.numberofcustomer = numberofcustomer;
}
public foodbooking() {
	// TODO Auto-generated constructor stub
}





}
