package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import utilities.TypeDress;

public class DressImpl extends GarmentImpl implements Serializable {
	
	Character size;
		
	// TODO Auto-generated constructor stub
	public DressImpl(String name, Double price, String brand, Boolean discount, Character size, Integer shelfN, TypeDress type, String URI) {
		super(name, price, brand, discount, shelfN, type, URI);
		this.size=size;
	}

	public Character getSize() {
		// TODO Auto-generated method stub
		return size;
	}

}
