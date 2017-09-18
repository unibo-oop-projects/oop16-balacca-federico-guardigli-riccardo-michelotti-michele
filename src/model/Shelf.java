package model;

import java.util.List;

public interface Shelf {
	
	public Integer getNShelf();
	public void setNShelf(int n);
	public int getPosXShelf();
	public int getPosYShelf();
	public void setPosShelf(int nX, int nY);
	//public void addShelf(int posX, int posY);
	//public void removeShelf(int n);
	//public void serializeListShelf();
	//public List<ShelfImpl> deserializeListShelf();
	//public void setPath();
}
