package model;

import java.util.List;

public interface Shop {
	
	public void addShelf(ShelfImpl s);
	
	public List<ShelfImpl> getListofShelfs();

}
