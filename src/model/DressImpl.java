package model;

import javax.print.attribute.Size2DSyntax;

public class DressImpl extends GarmentImpl implements Dress{
	
	Character size;

	
	public DressImpl(String name, Double price, String brand, Integer discount, Character size) {
		super(name, price, brand, discount);
		this.size=size;
		// TODO Auto-generated constructor stub
	}

	@Override
	public Character getSize() {
		// TODO Auto-generated method stub
		return size;
	}
	
	

}
