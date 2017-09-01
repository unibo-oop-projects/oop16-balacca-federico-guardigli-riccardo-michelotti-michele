package controller;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collector;

import javafx.scene.layout.Pane;
import model.Garment;
import model.GarmentImpl;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import utilities.SearchImpl;
import model.ShopImpl;
import view.filterbar.FilterBarController;
import model.SerializationUtil;

public class ControllerImpl implements Controller{

	
	private static final  Pane [][]INIT_SHOP = new Pane[10][8]; 
	private static final  String SHOP_FILE_NAME = "fileshop.dat";
	
	
	private FilterBarController fbc = FilterBarController.getIstance();
	private List<Garment> itemViewList;
	private ShopImpl shop = new ShopImpl(this.INIT_SHOP);
	FileOutputStream fileShop;
    
	
	
	
	
	
	
	
	
	 private static ControllerImpl istance=null; //riferimento all' istanza

	    private ControllerImpl() {}//costruttore

	    public static ControllerImpl getIstance() {
	        synchronized (ControllerImpl.class) {
	            if(istance==null){
	                    istance = new ControllerImpl();
	            }
	        }
	        return istance;
	    }
	
	
	

	@Override
	public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale ) {
		
		refresh();
		
		
		if(dress != TypeDress.ANY){
			
			this.itemViewList = SearchImpl.searchByType(itemViewList, dress);
			
		}
		
		if(fbc.isAdvfilterson()){
		
		    if( brand != Brand.ANY){
			
			    this.itemViewList = SearchImpl.searchByBrand(itemViewList, brand);
			
		    }
		
		    if ( size != DressSize.ANY){
			
		    	this.itemViewList = SearchImpl.searchBySize(itemViewList, size);
			
		    }
		
		    if (onSale == true){
			
		    	this.itemViewList = SearchImpl.searchByDiscount(itemViewList);
		    }
		
		}
		
		return this.itemViewList;
	}
	


	@Override
	public boolean loginMethod(String username, String password) {
		
  	    return true;	
		
		
	}

	@Override
	public String getItemName(int num) {
		
		
		return this.itemViewList.get(num).getName();
	}

	@Override
	public String getItemPrice(int num) {
		
		return this.itemViewList.get(num).getPrice().toString();
	}

	@Override
	public String getItemSize(int num) {
		
		return this.itemViewList.get(num).getSize().toString();
	}

	@Override
	public String getBrand(int num) {
		
		return this.itemViewList.get(num).getBrand().toString();
	}

	@Override
	public String getItemType(int num) {
		
		return this.itemViewList.get(num).getTypeDress().toString();
	}

	@Override
	public void createGarment(String name, Double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size) {
		
		shop.setSellList(new GarmentImpl(name,price, brand, discount, shelfN, type, URI, size));
		
		
	}
	
	public void modifyGarment(final int num, String name, Double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size){
		
		
		this.itemViewList.get(num).setName(name);
		this.itemViewList.get(num).setPrice(price);
		this.itemViewList.get(num).setBrand(brand);
		this.itemViewList.get(num).setDiscount(discount);
		this.itemViewList.get(num).setShelfNum(shelfN);
		this.itemViewList.get(num).setType(type);
		this.itemViewList.get(num).setPhoto(URI);
		this.itemViewList.get(num).setSize(size);
		
	}

	@Override
	public void deleteGarment(final int num) {
		
		this.shop.DelToSellList(num);
		
	}
	
	
	
	
	private List<Garment> refresh(){
		
		return this.itemViewList = shop.getSellList();
	} 
	
	
		
	
	
	
	
	
	

	@Override
	public void loadShop() {
		
		try {
			SerializationUtil.deserialize(SHOP_FILE_NAME);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void SaveShop() {
		
        this.createFile();
        
        try {
			SerializationUtil.serialize(shop, fileShop.toString());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
    
	
	private void createFile() {
		    try {
		      fileShop = new FileOutputStream(SHOP_FILE_NAME);
		    } catch (IOException e) {
		      System.out.println("Errore: " + e);
		      System.exit(1);
		    }
		  } 
		}


