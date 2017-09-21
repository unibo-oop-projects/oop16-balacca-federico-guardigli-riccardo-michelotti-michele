package controller;

import java.util.List;

import model.Garment;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface SearchController {
	
	
	 public List<Garment> search(final List<Garment> list, final TypeDress dress, final Brand brand, final DressSize size, final boolean onSale, final double priceMin, final double priceMax );

}
