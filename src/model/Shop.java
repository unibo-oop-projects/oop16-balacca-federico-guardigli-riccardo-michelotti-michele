package model;

import java.io.File;
import java.util.List;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import view.shopcreator.MyPane;

public interface Shop {
	
    public void insertNewGarment(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type, String URI, DressSize size, long codeNum);
		
    public void deleteGarment(final int num);
    
    public void modifyGarment(final int num, String name, double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size);
    
    public List<Garment> getistofGarment();
    
    public void addNewShelf(int n, int pX, int pY);
    
    public void deleteShelf(final int num);
    
    public void modifyShelf(final int num, int nX, int nY, int n);
    
	public List<Shelf> getListofShelfs();
	
	public int getPositionX(ShelfImpl s);
	
	public int getPositionY(ShelfImpl s);
	

}
