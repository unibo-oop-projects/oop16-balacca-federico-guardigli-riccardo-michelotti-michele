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
	private static final  String SHOP_PATH = "shop.ser";
	private static final  String SHELF_PATH = "shelf.ser";
	private static final  String GARMENT_PATH = "garment.ser";
	private static final  String DIRECTORY = System.getProperties().getProperty("user.home") + "\\ShopAssistant";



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
	public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale, double priceMin, double priceMax ) {
		
		//refresh();
		
		return sci.search(shop.getistofGarment(), dress, brand, size, onSale, priceMin, priceMax);
	
	}
	


	@Override
	public boolean loginMethod(String username, String password) {
		
  	    return true;	
			
	}
	
	@Override
	public void saveGarment() {        
        try {
			SerializationUtil.serialize(shop.getistofGarment(), GARMENT_PATH);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	@Override
	public List<Garment> loadGarments() throws ClassNotFoundException, IOException {
		 List<Garment> list;	
		 return  list = (List<Garment>) SerializationUtil.deserialize(GARMENT_PATH);
	}
	
	public void saveShelf() {
		try {
			SerializationUtil.serialize(shop.getListofShelfs(), SHELF_PATH);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public List<Shelf> loadShelf() throws ClassNotFoundException, IOException {
		List<Shelf> list;
		return list = (List<Shelf>) SerializationUtil.deserialize(SHELF_PATH);
	}
	
	
	
	
	public void saveShop() {
		
		SerializerController.saveShop(shop);
	}
	   
	@Override
	public Shop loadShop() throws ClassNotFoundException, IOException {

		   return SerializerController.loadShop(shop);
	}
	
	public static void inizializedDirectory(){
		File dir = new File(DIRECTORY);
		dir.mkdir();
	}
	
	public static void stampa(){
		System.out.println(DIRECTORY);
	}	
	
	public String getDirectory(){	
		return DIRECTORY;
	}
	
}
