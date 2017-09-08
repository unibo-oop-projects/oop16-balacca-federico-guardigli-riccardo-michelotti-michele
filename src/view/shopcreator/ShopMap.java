package view.shopcreator;

import utilities.ShopElement;

public interface ShopMap {

	public ShopElement[][] getShopMap();
	
	public void setElementOnMap(int x, int y, ShopElement elem);
	
	public ShopElement getElementFromMap(int x, int y);
}
