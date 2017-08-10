package model;

import java.util.List;

public interface Shop {
	
	public void addShelf(ShelfImpl s, int[][] pos);
	
	public List<ShelfImpl> getListofShelfs();
	
	public int[][] getPosition(ShelfImpl s);
	
	public void removeShelf(ShelfImpl s);

}
