package controller;


import java.util.Iterator;
import model.Garment;
import model.ShopImpl;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class GarmentManager {
	
	
	
		static void addGarmentToShop(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String URI, DressSize size, ShopImpl shop){
			
				shop.insertNewGarment(name, price, brand, discount, shelfN, type, URI, size, shop.getCodeCounter().getCode());
			
		}
		
		
		
		static void modifyGarmentToShop(ShopImpl shop, String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String uri, DressSize size, long code){
			
			shop.modifyGarment(name, price, brand, discount, shelfN, type, uri, size, code);
    		/*for(Garment elem : shop.getistofGarment()){
    			if(elem.getCodeNum() == code){
    				elem.setName(name);
    				elem.setPrice(price);
    				elem.setBrand(brand);
    				elem.setDiscount(discount);
    				elem.setShelfNum(shelfN);
    				elem.setType(type);
    				elem.setPhoto(uri);
    				elem.setSize(size);
    			}
    		}*/
		}
		
		
		
		static void deleteGarmentToShop(long code, ShopImpl shop){
			
				for (Iterator<Garment> iterator = shop.getistofGarment().iterator(); iterator.hasNext(); ) {
			    
						Garment garment = iterator.next();
						
						if (garment.getCodeNum() == code) {
			       
								iterator.remove();
			    
						}								
				}
		}
	

}
