package controller;

import java.util.List;

import model.Garment;
import model.GarmentImpl;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import utilities.SearchImpl;
import model.ShopImpl;
import view.filterbar.FilterBarController;

public class ControllerImpl implements Controller{

	
	private static final  int [][]INIT_SHOP = new int[15][45]; 
	
	
	private List<Garment> itemViewList;
	private ShopImpl Shop = new ShopImpl(this.INIT_SHOP);
	
	
	@Override
	public List<Garment> simpleSearh(TypeDress dress) {
		
		refresh();
	    
	    return SearchImpl.searchByType(this.itemViewList, dress);
	}

	@Override
	public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale ) {
		
		refresh();
		
		if(dress != TypeDress.ANY){
			
			this.itemViewList = SearchImpl.searchByType(itemViewList, dress);
		}
		
		if( brand != Brand.ANY){
			
			this.itemViewList = SearchImpl.searchByBrand(itemViewList, brand);
			
		}
		
		if ( size != DressSize.ANY){
			
			this.itemViewList = SearchImpl.searchBySize(itemViewList, size);
			
		}
		
		if (onSale == true){
			
			this.itemViewList = SearchImpl.searchByDiscount(itemViewList);
		}
		
		return this.itemViewList;
	}

	@Override
	public void loginMethod(String username, String password) {
		
		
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
	
	
	private List<Garment> refresh(){
		
		return this.itemViewList.stream().collect(Shop.getSellList());
	}

	@Override
	public void createGarment(String name, Double price, String brand, boolean discount, Integer shelfN, TypeDress type, String URI) {
		
		shop.addToSellList(new GarmentImpl(name,price, brand, discount, shelfN, type, URI));
		
		
	}

	@Override
	public void deleteGarment(final int num) {
		
		this.Shop.DelToSellList(num);
		
	}

}
