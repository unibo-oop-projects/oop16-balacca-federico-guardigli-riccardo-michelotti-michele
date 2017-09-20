package controller;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import utilities.ShopElement;
import view.shopcreator.ShopMapImpl;

public interface MapController {
	
	
	public void loadMap(Pane[][] gridPane,GridPane grd_shop, ShopMapImpl map);
	
	
	public void  addNewElement(int x, int y, ShopElement elem, Pane[][] gridPane, ShopMapImpl map);
	
	
	public void setAngleOfElement(int x, int y, Pane[][] gridPane, ShopMapImpl map);
	
	
	public void deleteElementOnMap(int x, int y, Pane[][] gridPane, ShopMapImpl map);
	

}
