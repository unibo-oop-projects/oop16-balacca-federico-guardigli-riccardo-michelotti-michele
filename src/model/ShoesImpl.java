package model;

import java.io.Serializable;

import utilities.TypeDress;

public class ShoesImpl extends GarmentImpl implements Serializable {
	
	private int size;

	public ShoesImpl(String name, Double price, String brand, Boolean discount, Integer size, Integer shelfN, TypeDress type, String URI) {
		super(name, price, brand, discount, shelfN, type, URI);
		this.size=size;
		// TODO Auto-generated constructor stub
	}

	public Integer getSize() {
		// TODO Auto-generated method stub
		return size;
	}

}
