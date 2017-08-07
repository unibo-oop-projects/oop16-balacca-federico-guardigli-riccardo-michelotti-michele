package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class DressImpl extends GarmentImpl implements Serializable {
	
	Character size;
		
	// TODO Auto-generated constructor stub
	public DressImpl(String name, Double price, String brand, Integer discount, Character size) {
		super(name, price, brand, discount);
		this.size=size;
	}

	public Character getSize() {
		// TODO Auto-generated method stub
		return size;
	}

}
