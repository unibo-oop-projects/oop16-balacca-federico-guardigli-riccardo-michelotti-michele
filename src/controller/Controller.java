package controller;

import java.util.List;

import model.Garment;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Controller {
	
	
	List<Garment> simpleSearh(TypeDress dress);
	
	List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale);
	
	void loginMethod(final String username, final String password);
	

}
