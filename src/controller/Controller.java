package controller;

import java.util.List;

import model.Garment;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Controller {
	
	
	
	
	List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale, double priceMin, double priceMax);
	
	boolean loginMethod(final String username, final String password);
	
    
	void openItemDetails(int num);	
	
	void createGarment(final String name, final double price, final Brand brand, final boolean discount, final Integer shelfN, final TypeDress type, final String URI, final DressSize size);
	
	void modifyGarment(final int num, final String name, final double price, final Brand brand, final boolean discount, 
			           final Integer shelfN, final TypeDress type, final String URI, final DressSize size);
	
	void deleteGarment( final int num);
	
	/*void loadShop();
	
	void SaveShop();*/
	
	
	

}
