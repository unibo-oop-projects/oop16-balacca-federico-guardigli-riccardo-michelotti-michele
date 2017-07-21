package model;

import java.util.List;

public interface Shelf {
	
	public Integer getNShelf();
	public Integer setNShelf(Integer n);
	public List<Garment> getContents();
	public List<Garment> setContents(List<Garment> list);
	public Integer[][] getPosShelf();
	public Integer[][] setPosShelf(Integer[][] n);


}
