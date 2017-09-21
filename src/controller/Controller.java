package controller;


import java.io.IOException;
import java.util.List;
import model.Garment;
import model.Shelf;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Controller {
	
	
	public List<Shelf> getShelfList();
	
	
	public void createNewShelf(int x, int y);
	
	
	public List<Garment> getGarmentList();
	
	
	public void createNewGarment(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type, String URI, DressSize size);
	
	
	public void deleteGarmentToShop(long code);
	
	
	public void modifyGarmentToshop(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String uri, DressSize size, long code);
	
	
	public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale, double priceMin, double priceMax);
	
	
	public boolean loginMethod(final String username, final String password);		
	
	
	public void saveShop();
	
	
	public void loadShop() throws ClassNotFoundException, IOException;
}
