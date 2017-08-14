package controller;

import java.util.List;

import model.Garment;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import utilities.SearchImpl;
import model.ShopImpl;

public class ControllerImpl implements Controller{

	
	private static final  int [][]INIT_SHOP = new int[15][45]; 
	
	
	List<Garment> itemViewList;
	ShopImpl Shop = new ShopImpl(this.INIT_SHOP);
	@Override
	public List<Garment> simpleSearh(TypeDress dress) {
		
		refresh();
	    
	    return SearchImpl.searchByType(this.itemViewList, dress);
	}

	@Override
	public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale) {
		
		return null;
	}

	@Override
	public void loginMethod(String username, String password) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getItemName(int num) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getItemPrice(int num) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getItemSize(int num) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getBrand(int num) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getItemType(int num) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	private List<Garment> refresh(){
		
		return this.itemViewList.stream().collect(Shop.getSellList());
	}

}
