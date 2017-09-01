package controller;

import java.util.List;

import model.Garment;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Controller {
	
	
	
	
	List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale);
	
	boolean loginMethod(final String username, final String password);
	
	String getItemName(final int num);
	
	String getItemPrice(final int num);
	
	String getItemSize(final int num);
	
	String getBrand(final int num);
	
	String getItemType(final int num);
	
	void createGarment(final String name, final Double price, final Brand brand, final boolean discount, final Integer shelfN, final TypeDress type, final String URI, final DressSize size);
	
	void modifyGarment(final int num, final String name, final Double price, final Brand brand, final boolean discount, 
			           final Integer shelfN, final TypeDress type, final String URI, final DressSize size);
	
	void deleteGarment( final int num);
	
	void loadShop();
	
	void SaveShop();
	
	
	

}
