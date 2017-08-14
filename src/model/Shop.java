package model;

import java.util.List;

import utilities.TypeDress;

public interface Shop {
		
	public List<ShelfImpl> getListofShelfs();
	
	public int[][] getPosition(ShelfImpl s);
		

}
