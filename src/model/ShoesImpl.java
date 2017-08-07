package model;

import java.io.Serializable;

public class ShoesImpl extends GarmentImpl implements Serializable {
	
	Character size;

	public ShoesImpl(String name, Double price, String brand, Integer discount, Character size) {
		super(name, price, brand, discount);
		this.size=size;
		// TODO Auto-generated constructor stub
	}

	public Character getSize() {
		// TODO Auto-generated method stub
		return size;
	}

}
