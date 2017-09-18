package view.shopcreator;

import java.io.Serializable;

import utilities.ShopElement;

public class ShopMapImpl implements ShopMap, Serializable {

	
	ShopElement[][] map;
	private static ShopMapImpl istance=null;
	
	private ShopMapImpl() {
		
		this.map = new ShopElement[10][8];
		
		for(int i = 0; i < 10; i++ ){
			for(int j = 0; j < 8; j++){
        	
			this.map[i][j] = ShopElement.NONE;
			}
		}	
		
	}
	

    public static ShopMapImpl getIstance() {
        synchronized (ShopMapImpl.class) {
            if(istance==null){
                    istance = new ShopMapImpl();
            }
        }
        return istance;
    }
	
	@Override
	public ShopElement[][] getShopMap() {
		
		return this.map;
	}

	@Override
	public void setElementOnMap(int x, int y, ShopElement elem) {
		
		this.map[x][y] = elem;

	}


	@Override
	public ShopElement getElementFromMap(int x, int y) {
		
		return map[x][y];
	}

}
