package model;

import java.util.List;

public interface Shelf {
	
	public Integer getNShelf();
	public void setNShelf(int n);
	public List<Garment> getContents();
	public void setContents(List<Garment> list);
	public int[][] getPosShelf();
	public void setPosShelf(int[][] n);

}
