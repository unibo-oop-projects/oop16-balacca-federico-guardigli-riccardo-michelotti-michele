package utilities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import model.Garment;

public  class SearchImpl {
	


	public static List<Garment> searchByType(final List<Garment> list, final TypeDress typeDress) {
		
		
		 return  list.stream().filter(x -> x.getTypeDress() == typeDress).collect(Collectors.toList());
		
		
	}


	
	public static List<Garment> searchByDiscount(final List<Garment> list) {
		
		
		
		return list.stream().filter(x -> x.getDiscount() == true).collect(Collectors.toList());
	}


	
	public static List<Garment> searchByBrand(final List<Garment> list, final Brand brand) {
		
	    return list.stream().filter(x -> x.getBrand() == brand).collect(Collectors.toList());
	    
	}

	
	public static List<Garment> searchBySize(final List<Garment> list, final DressSize size){
		
		return list.stream().filter(x -> x.getSize() == size).collect(Collectors.toList());
		
	}

	
	public static List<Garment> searchByName(final List<Garment> list, final String name) {
		
		return list.stream().filter(x -> x.getName() == name).collect(Collectors.toList());
	
	}
	
	public static List<Garment> searchByPrice(final List<Garment> list, final double min, final double max) {
		
		return list.stream().filter(x -> x.getPrice() >= min).filter(x-> x.getPrice() <= max).collect(Collectors.toList());
	}

	public static List<Garment> searchByShelf(final List<Garment> list, final int num){
		
		return list.stream().filter(x-> x.getShelfNum() == num).collect(Collectors.toList());
		
	}
}
