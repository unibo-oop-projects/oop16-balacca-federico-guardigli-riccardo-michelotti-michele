package controller;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javafx.scene.layout.Pane;
import model.Garment;
import model.GarmentImpl;
import model.IdCodeCounterImpl;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import utilities.SearchImpl;
import model.ShopImpl;
import view.filterbar.FilterBarController;
import view.itemdetails.ItemdetailsController;
import model.SerializationUtil;
import model.Shelf;
import model.ShelfImpl;
import model.Shop;

public class ControllerImpl implements Controller{


	
	private FilterBarController fbc = FilterBarController.getIstance();
	
	private SearchControllerImpl sci = SearchControllerImpl.getIstance();
	private IdCodeCounterImpl icc = IdCodeCounterImpl.getIstance();
	private ShopImpl shop = ShopImpl.getIstance();	
	private static ControllerImpl istance=null; //riferimento all' istanza



	    public ControllerImpl() {}//costruttore

	    public static ControllerImpl getIstance() {
	        synchronized (ControllerImpl.class) {
	            if(istance==null){
	                    istance = new ControllerImpl();
	            }
	        }
	        return istance;
	    }	  

	    
	    
		@Override
		public List<Garment> getGarmentList() {
			
			return this.shop.getistofGarment();
			
		}
		
		
		
		@Override
		public void createNewGarment(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String URI, DressSize size) {
			shop.insertNewGarment(name, price, brand, discount, shelfN, type, URI, size, icc.getCode());
			this.saveShop();
		}
		

	    
	@Override
	public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale, double priceMin, double priceMax ) {
		
		//refresh();
		
		return sci.search(this.shop.getistofGarment(), dress, brand, size, onSale, priceMin, priceMax);
	
	}
	


	@Override
	public boolean loginMethod(String username, String password) {
		
  	    return true;	
			
	}
	
	
	
	public void saveShop() {
		
		SerializerController.saveShop(shop);
	}
	   
	@Override
	public void loadShop() throws ClassNotFoundException, IOException {

		   this.shop = SerializerController.loadShop(this.shop);
	}


	


	

	
}
