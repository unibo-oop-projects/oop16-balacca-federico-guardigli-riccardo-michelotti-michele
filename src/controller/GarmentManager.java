package controller;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import model.Garment;
import model.Shop;
import model.ShopImpl;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class GarmentManager {
	
	
	static void addGarmentToShop(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String URI, DressSize size, ShopImpl shop){
		
		shop.insertNewGarment(name, price, brand, discount, shelfN, type, URI, size, shop.getCodeCounter().getCode());
		
	}
	
	
	
	static int searchGarmentToShop(long code, ShopImpl shop){
		
		for(Garment garment : shop.getistofGarment()){ 
		    
		    if (garment.getCodeNum() == code) {
		    	
		        return shop.getistofGarment().indexOf(garment);
		    }
		}
		
		return 0;
		
	}
	
	
	
	static void DeleteGarment(long code, ShopImpl shop){
		
		for (Iterator<Garment> iterator = shop.getistofGarment().iterator(); iterator.hasNext(); ) {
		    Garment garment = iterator.next();
		    if (garment.getCodeNum() == code) {
		        iterator.remove();
		    }
		
		/*for(Garment garment : shop.getistofGarment()){
			
			if(garment.getCodeNum() == code){
				
				shop.deleteGarment(shop.getistofGarment().indexOf(garment));
				
			}
		}	*/
	
		}
	}
	

}
