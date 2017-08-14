package model;

import java.util.List;

public interface Shelf {
	
	public Integer getNShelf();
	public void setNShelf(int n);
	public List<GarmentImpl> getContents();
	public void setContents(List<GarmentImpl> list);
	public int[][] getPosShelf();
	public void setPosShelf(int[][] n);
	public void addShelf(int[][] pos);
	public void removeShelf(int n);
	public void serializeListShelf();
	public List<ShelfImpl> deserializeListShelf();
}
