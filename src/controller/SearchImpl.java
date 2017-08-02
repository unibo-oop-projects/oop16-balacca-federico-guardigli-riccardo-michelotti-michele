package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import model.Garment;

public class SearchImpl implements Search {
	

	@Override
	public List<Garment> searchByType(List<Garment> list, TypeDress typeDress) {
		
		
		 return  list.stream().filter(x -> x.getTypeDress() == typeDress).collect(Collectors.toList());
		
		
	}


	@Override
	public List<Garment> searchByDiscount(List<Garment> list, boolean discount) {
		
		
		
		return list.stream().filter(x -> x.getDiscount() == discount).collect(Collectors.toList());
	}


	@Override
	public List<Garment> searchByBrand(List<Garment> list, String brand) {
		
	    return list.stream().filter(x -> x.getBrand() == brand).collect(Collectors.toList());;
	    
	}


	@Override
	public List<Garment> searchByName(List<Garment> list, String name) {
		
		return list.stream().filter(x -> x.getName() == name).collect(Collectors.toList());;
	
	}

}
