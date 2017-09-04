package controller;

import java.io.FileOutputStream;
import java.io.IOException;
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

public class ControllerImpl implements Controller{

	
	//private static final  Pane [][]INIT_SHOP = new Pane[10][8]; 
	//private static final  String SHOP_FILE_NAME = "fileshop.dat";
	
	
	private FilterBarController fbc = FilterBarController.getIstance();
	//private ItemdetailsController idc = ItemdetailsController.getIstance();
	private SearchControllerImpl sci = SearchControllerImpl.getIstance();
	private IdCodeCounterImpl icc = IdCodeCounterImpl.getIstance();
	private List<Garment> itemViewList;
	private ShopImpl shop = ShopImpl.getIstance();
	//FileOutputStream fileShop;
    
	
	
	
	
	
	
	
	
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
		
		return sci.search(shop.getGarmentList(), dress, brand, size, onSale);
	
	}
	


	@Override
	public boolean loginMethod(String username, String password) {
		
  	    return true;	
			
	}

	
	public void openItemDetails(int num){
		
	/*	for(Garment t : shop.getSellList()){
			
			if(t == this.itemViewList.get(num)){
				
			   this.idc.setTxt_name(t.getName());
			   this.idc.setTxt_price(Double.toString(t.getPrice()));
			   this.idc.setChb_brand(t.getBrand());
			   this.idc.setChk_discount(t.getDiscount());
			   this.idc.setTxt_shelf(Integer.toString(t.getShelfNum()));
			   this.idc.setChb_type(t.getTypeDress());
			   this.idc.setImg_item(t.getPhoto());
			   this.idc.setChb_size(t.getSize());
				
			}
			
			view.utils.Utils.NewWindow( "/view/itemdetails/Itemdetails.fxml",idc);
			
		}*/
		//this.itemViewList = shop.getSellList().stream().filter(x-> x == this.itemViewList.get(num)).collect(Collectors.toList())
	
	}

	@Override
	public void createGarment(String name, double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size) {
		
		System.out.println("oggetti in negozio : " + shop.getGarmentList().size());
		
		shop.addToGarmentList(new GarmentImpl(name,price, brand, discount, shelfN, type, URI, size, this.icc.getCode()));
		
		SerializerController.inizializedDirectory(shop);
		SerializerController.saveShop(shop);
		
		
		System.out.println("oggetti in negozio : " + shop.getGarmentList().size());
		System.out.println(shop.getGarmentList().get(0).getName());
		System.out.println(shop.getGarmentList().get(0).getPhoto());
		System.out.println(shop.getGarmentList().get(0).getPrice());
		System.out.println(shop.getGarmentList().get(0).getShelfNum());
		System.out.println(shop.getGarmentList().get(0).getBrand());
		
	}
	
	public void modifyGarment(final int num, String name, double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size){
		
		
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
		
		this.shop.DelToGarmentList(num);
		
	}
	
	
	
	public void loadShop(){
		
		
		this.shop = SerializerController.loadShop( shop);
		
		System.out.println(this.shop.getGarmentList().size());
		
		/*System.out.println(shop.getGarmentList().get(0).getName());
		System.out.println(shop.getGarmentList().get(0).getPhoto());
		System.out.println(shop.getGarmentList().get(0).getPrice());
		System.out.println(shop.getGarmentList().get(0).getShelfNum());
		System.out.println(shop.getGarmentList().get(0).getBrand());
		
		System.out.println("-------------------------------");
		
		System.out.println(shop.getGarmentList().get(1).getName());
		System.out.println(shop.getGarmentList().get(1).getPhoto());
		System.out.println(shop.getGarmentList().get(1).getPrice());
		System.out.println(shop.getGarmentList().get(1).getShelfNum());
		System.out.println(shop.getGarmentList().get(1).getBrand());
		*/
	}
	
	
	
	
	
	private List<Garment> refresh(){
		
		return this.itemViewList = shop.getGarmentList();
	} 
	
	
		
	
	
	
	
	
	
/*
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
	 } */
		
}


