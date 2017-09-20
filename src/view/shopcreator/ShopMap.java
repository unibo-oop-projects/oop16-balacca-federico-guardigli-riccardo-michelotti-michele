package view.shopcreator;

import utilities.ShopElement;

public interface ShopMap {

	public ShopElement[][] getShopMap();
	
	public double[][] getAngleMap();
	
	public void setElementOnMap(int x, int y, ShopElement elem);
	
	public void setAngleElement(int x, int y, double angle);
	
	public ShopElement getElementFromMap(int x, int y);

	public double getAngleElement(int x, int y);
		

}
