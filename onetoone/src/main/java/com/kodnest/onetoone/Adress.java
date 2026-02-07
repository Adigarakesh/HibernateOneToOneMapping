package com.kodnest.onetoone;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Adress {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int addrid;
	int streetNo;
	String streetname;
	String city;
	String state;
	String country;
	
	public Adress() {
		super();
	}
	public Adress(int addrid, int streetNo, String streetname, String city, String state, String country) {
		super();
		this.addrid = addrid;
		this.streetNo = streetNo;
		this.streetname = streetname;
		this.city = city;
		this.state = state;
		this.country = country;
	}
	public Adress(int streetNo, String streetname, String city, String state, String country) {
		super();
		this.streetNo = streetNo;
		this.streetname = streetname;
		this.city = city;
		this.state = state;
		this.country = country;
	}
	public int getId() {
		return addrid;
	}
	public void setId(int id) {
		this.addrid = id;
	}
	public int getStreetNo() {
		return streetNo;
	}
	public void setStreetNo(int streetNo) {
		this.streetNo = streetNo;
	}
	public String getSname() {
		return streetname;
	}
	public void setSname(String sname) {
		this.streetname = streetname;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	

}
