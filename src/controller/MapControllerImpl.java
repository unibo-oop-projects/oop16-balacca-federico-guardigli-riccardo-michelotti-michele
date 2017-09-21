package controller;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import utilities.ShopElement;
import view.shopcreator.ShopMapImpl;

public class MapControllerImpl implements MapController {
	
	private final static int ANGLE_ZERO = 0;
	private static MapControllerImpl istance=null; //riferimento all' istanza
	private ControllerImpl ci = ControllerImpl.getIstance();
	
    private MapControllerImpl() {
    	
    }//costruttore

    
    public static MapControllerImpl getIstance() {
        synchronized (MapControllerImpl.class) {
            if(istance==null){
                    istance = new MapControllerImpl();
            }
        }
        return istance;
    }
	
	
	public void loadMap(Pane[][] gridPane,GridPane grd_shop, ShopMapImpl map){
		
		
    	System.out.println(map);
    		
    		
    		for(int i = 0; i < 10; i++ ){
    			for(int j = 0; j < 8; j++){
            	
        		    Pane pane = new Pane();
        		    
    				switch(map.getElementFromMap(i, j) ){
    				
    				case  SHELF:
    					
    					grd_shop.add(pane, i, j);
    					gridPane[i][j] = pane;
    					gridPane[i][j].getChildren().add(new ImageView(new Image("shelf.png")));
    					gridPane[i][j].setRotate(map.getAngleElement(i, j));
    					gridPane[i][j].setVisible(true);
    					break;
    					
    				case YOU_ARE_HERE:
    					
    					grd_shop.add(pane, i, j);
    					gridPane[i][j] = pane;
    					gridPane[i][j].getChildren().add(new ImageView(new Image("URHere.png")));
    					gridPane[i][j].setRotate(map.getAngleElement(i, j));
    					gridPane[i][j].setVisible(true);
    					break;
    					
    				case DOOR:
    					
    					grd_shop.add(pane, i, j);
    					gridPane[i][j] = pane;
    					gridPane[i][j].getChildren().add(new ImageView(new Image("door.png")));
    					gridPane[i][j].setRotate(map.getAngleElement(i, j));
    					gridPane[i][j].setVisible(true);
    					break;
    					
    				case PC:
    					
    					grd_shop.add(pane, i, j);
    					gridPane[i][j] = pane;
    					gridPane[i][j].getChildren().add(new ImageView(new Image("pc.png")));
    					gridPane[i][j].setRotate(map.getAngleElement(i, j));
    					gridPane[i][j].setVisible(true);
    					break;
    					
    				case CASH:
    				
    					grd_shop.add(pane, i, j);
    					gridPane[i][j] = pane;
    					gridPane[i][j].getChildren().add(new ImageView(new Image("casse_pagamenti_2.jpg")));
    					gridPane[i][j].setRotate(map.getAngleElement(i, j));
    					gridPane[i][j].setVisible(true);
    					break;
    				
    				default:
    					
    					grd_shop.add(pane, i, j);
    					gridPane[i][j] = pane;
    					gridPane[i][j].setRotate(map.getAngleElement(i, j));
    					gridPane[i][j].setVisible(false);
    					
    				}
    			}
    		}
		
	}

	
	public void  addNewElement(int x, int y, ShopElement elem, Pane[][] gridPane, ShopMapImpl map){

		
		gridPane[x][y].getChildren().clear();
    	
    	
    	if(elem == ShopElement.SHELF){
    	
    		map.setElementOnMap(x, y, ShopElement.SHELF);
    	gridPane[x][y].getChildren().add(new ImageView(new Image("shelf.png")));
    	ci.createNewShelf(x, y);
    	
    	
    	}else if(elem == ShopElement.YOU_ARE_HERE){
    		
    		map.setElementOnMap(x, y, ShopElement.YOU_ARE_HERE);
    		gridPane[x][y].getChildren().add(new ImageView(new Image("URHere.png")));
    	
    	}else if(elem == ShopElement.DOOR){
    		
    		map.setElementOnMap(x, y, ShopElement.DOOR);
    		gridPane[x][y].getChildren().add(new ImageView(new Image("door.png")));
    		
    	}else if(elem == ShopElement.PC){
    		
    		map.setElementOnMap(x, y, ShopElement.PC);
    		gridPane[x][y].getChildren().add(new ImageView(new Image("pc.png")));
    		
    	}else if(elem == ShopElement.CASH){
    		
    		map.setElementOnMap(x, y, ShopElement.CASH);
    		gridPane[x][y].getChildren().add(new ImageView(new Image("casse_pagamenti_2.jpg")));
    		
    	}else {
        	
        }
		
	}


    public void setAngleOfElement(int x, int y, Pane[][] gridPane, ShopMapImpl map){
    	
    	gridPane[x][y].setRotate(map.getShopMap()[x][y].getAngle());
    	map.setAngleElement(x, y, map.getShopMap()[x][y].getAngle());
    	
    	
    }


    public void deleteElementOnMap(int x, int y, Pane[][] gridPane, ShopMapImpl map){
    	
    	gridPane[x][y].getChildren().clear();
    	gridPane[x][y].setVisible(false);
    	map.setElementOnMap(x, y, ShopElement.NONE);
    	map.setAngleElement(x, y, ANGLE_ZERO);
    	
    }

}
