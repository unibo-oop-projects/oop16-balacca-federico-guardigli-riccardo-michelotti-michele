package controller;

import java.io.IOException;
import java.util.List;

import model.Garment;
import model.Shelf;
import model.Shop;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Controller {
	
	
	
	
	public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale, double priceMin, double priceMax);
	
	public boolean loginMethod(final String username, final String password);	
	
	public void saveGarment();
	
	public List<Garment> loadGarments() throws ClassNotFoundException, IOException;
	
	public void saveShelf();
	
	public List<Shelf> loadShelf() throws ClassNotFoundException, IOException;
	
	public void saveShop(Shop shop);
	
	public Shop loadShop() throws ClassNotFoundException, IOException;
}
