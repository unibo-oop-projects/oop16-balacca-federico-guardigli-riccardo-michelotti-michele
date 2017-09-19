package controller;

import java.util.List;

import model.Garment;
import model.Shop;
import model.ShopImpl;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class GarmentMenager {
	
	
	static void addGarmentToShop(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String URI, DressSize size, ShopImpl shop){
		
		shop.insertNewGarment(name, price, brand, discount, shelfN, type, URI, size, shop.getCodeCounter().getCode());
		
	}
	
	
	
	void modifyGarmentToShop(){}
	
	
	
	static void DeleteGarment(long code, ShopImpl shop){
		
		for(Garment garment : shop.getistofGarment()){
			
			if(garment.getCodeNum() == code){
				
				shop.deleteGarment(shop.getistofGarment().indexOf(garment));
				
			}
		}	
	}
	
	

}
