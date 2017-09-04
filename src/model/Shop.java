package model;

import java.io.File;
import java.util.List;

import utilities.TypeDress;

public interface Shop {
		
	public List<ShelfImpl> getListofShelfs();
	
	public int getPositionX(ShelfImpl s);
	
	public int getPositionY(ShelfImpl s);
	
	public void createDirectory(String directory);

}
