package model;

import java.io.File;
import java.util.List;

import utilities.TypeDress;
import view.shopcreator.MyPane;

public interface Shop {
		
	public List<ShelfImpl> getListofShelfs();
	
	public int getPositionX(ShelfImpl s);
	
	public int getPositionY(ShelfImpl s);
	

}
