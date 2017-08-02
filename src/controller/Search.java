package controller;

import java.util.List;

import model.Garment;

public interface Search {
	
	 List<Garment> searchByType(List<Garment> list, TypeDress typeDress);
	 
	  List<Garment> searchByDiscount(List<Garment> list, boolean discount);
	 
	  List<Garment> searchByBrand(List<Garment> list, String brand);
	  
	  List<Garment> searchByName(List<Garment> list, String name); 
	 
}
