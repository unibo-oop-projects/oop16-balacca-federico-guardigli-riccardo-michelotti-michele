package model;

import java.util.List;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Shop {
	
    void insertNewGarment(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type, String URI, DressSize size, long codeNum);
		
    void deleteGarment(final int num);
    
    void modifyGarment(final int num, String name, double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size);
    
    List<Garment> getistofGarment();
    
    void addNewShelf(int n, int pX, int pY);
    
    void deleteShelf(final int num);
    
    void modifyShelf(final int num, int nX, int nY, int n);
    
	List<Shelf> getListofShelfs();
	
	int getPositionX(ShelfImpl s);
	
	int getPositionY(ShelfImpl s);
	

}
