package view.shopcreator;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXToggleButton;

import controller.ControllerImpl;
import controller.SerializerController;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import model.Garment;
import view.itemdetails.ItemdetailsController;
import view.utils.Utils;
import utilities.ShopElement;


public final class ShopCreatorController {
	
	private final static int ANGLE_ZERO = 0;

    @FXML
    private GridPane grd_shop;

    @FXML
    private JFXButton btn_insertgarment;

    @FXML
    private JFXToggleButton tgl_editor;

    @FXML
    private JFXButton btn_saveshop;

    @FXML
    private FlowPane flp_list;
    
    @FXML
    private VBox vbox_menu;
    
    @FXML
    private TextField txt_xcoord;

    @FXML
    private TextField txt_ycoord;

    @FXML
    private JFXButton btn_Insert;
    

    @FXML
    private JFXButton btn_rotate;

    @FXML
    private JFXButton btn_delete;
    
    @FXML
    private VBox vbx_modifier;
    
    @FXML
    private ChoiceBox<ShopElement> csb_element;
    
    private Pane[][] gridPane = new Pane[10][8];
    
    ShopMapImpl map = ShopMapImpl.getIstance();
    ControllerImpl ci = ControllerImpl.getIstance();
    
    private int x;
    private int y;

    
    
    private static ShopCreatorController istance=null; //riferimento all' istanza

    private ShopCreatorController() {}//costruttore

    public static ShopCreatorController getIstance() {
        synchronized (ShopCreatorController.class) {
            if(istance==null){
                    istance = new ShopCreatorController();
            }
        }
        return istance;
    }

    
    @FXML
    public void initialize() {
    	
    	Utils.loadSidebar(vbox_menu);
    	this.csb_element.getItems().addAll(ShopElement.values());
    	
    	map = SerializerController.loadShopMap(map);
    	System.out.println(map);
    		
    		
    		for(int i = 0; i < 10; i++ ){
    			for(int j = 0; j < 8; j++){
            	
        		    Pane pane = new Pane();
        		    
    				switch(map.getElementFromMap(i, j) ){
    				
    				case  SHELF:
    					
    					this.grd_shop.add(pane, i, j);
    					this.gridPane[i][j] = pane;
    					this.gridPane[i][j].getChildren().add(new ImageView(new Image("shelf.png")));
    					this.gridPane[i][j].setRotate(this.map.getAngleElement(i, j));
    					this.gridPane[i][j].setVisible(true);
    					break;
    					
    				case YOU_ARE_HERE:
    					
    					this.grd_shop.add(pane, i, j);
    					this.gridPane[i][j] = pane;
    					this.gridPane[i][j].getChildren().add(new ImageView(new Image("URHere.png")));
    					this.gridPane[i][j].setRotate(this.map.getAngleElement(i, j));
    					this.gridPane[i][j].setVisible(true);
    					break;
    					
    				case DOOR:
    					
    					this.grd_shop.add(pane, i, j);
    					this.gridPane[i][j] = pane;
    					this.gridPane[i][j].getChildren().add(new ImageView(new Image("door.png")));
    					this.gridPane[i][j].setRotate(this.map.getAngleElement(i, j));
    					this.gridPane[i][j].setVisible(true);
    					break;
    					
    				case PC:
    					
    					this.grd_shop.add(pane, i, j);
    					this.gridPane[i][j] = pane;
    					this.gridPane[i][j].getChildren().add(new ImageView(new Image("pc.png")));
    					this.gridPane[i][j].setRotate(this.map.getAngleElement(i, j));
    					this.gridPane[i][j].setVisible(true);
    					break;
    					
    				case CASH:
    				
    					this.grd_shop.add(pane, i, j);
    					this.gridPane[i][j] = pane;
    					this.gridPane[i][j].getChildren().add(new ImageView(new Image("casse_pagamenti_2.jpg")));
    					this.gridPane[i][j].setRotate(this.map.getAngleElement(i, j));
    					this.gridPane[i][j].setVisible(true);
    					break;
    				
    				default:
    					
    					this.grd_shop.add(pane, i, j);
    					this.gridPane[i][j] = pane;
    					this.gridPane[i][j].setRotate(this.map.getAngleElement(i, j));
    					this.gridPane[i][j].setVisible(false);
    					
    				}
    				
    					
    				
    			}
    		}
    	
   
    		garmentListView(ci.getGarmentList());	
    	

    }
    
    
    public void garmentListView(List<Garment> list){
    	
    	clearFlb_list();
		
		VBox vBox = new VBox();
		
		vBox.setAlignment(Pos.TOP_LEFT);

		
		for(Garment elem : list){
					
			BorderPane borderPane = new BorderPane();
			HBox hBox = new HBox();
			List<JFXButton> deletebutton = new ArrayList<>();
			JFXButton buttonModify = new JFXButton("Modify");
			JFXButton buttonDelete = new JFXButton("Delete");
			deletebutton.add(new JFXButton("Delete"));
			
			buttonDelete.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
				
				@Override
				public void handle(MouseEvent event) {
					
					ci.deleteGarmentToShop(elem.getCodeNum());
					
				};
				
			});
			
			buttonModify.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
				
				@Override
				public void handle(MouseEvent event) {
					
					ItemdetailsController itc = ItemdetailsController.getIstance();
			    	
			    	itc.setAdmin(true);
			    	itc.setMode(1);
			    	view.utils.Utils.newWindow( "/view/itemdetails/Itemdetails.fxml",itc);
					
				};
				
			});
		
			
			ImageView image;
			image = new ImageView(new Image(elem.getPhoto(),true));
			image.setCache(true);
			image.setFitHeight(150);
			image.setFitWidth(150);
			image.setPreserveRatio(true);
			image.setSmooth(true);

			Label label = new Label(elem.getName());
			label.setGraphic(image);
			label.setContentDisplay(ContentDisplay.BOTTOM);
			
			
			borderPane.setCenter(label);
			
			
			borderPane.setBottom(hBox);
			hBox.getChildren().add(buttonModify);
			hBox.getChildren().add(buttonDelete);
			vBox.getChildren().add(borderPane);
			//vBox.getChildren().add(hBox);
			this.flp_list.getChildren().add(borderPane);		
	
		}
	}


    @FXML
    public void activeEditor(MouseEvent event) {
    	
    	Utils.playSound("click"+ThreadLocalRandom.current().nextInt(1, 3 + 1)+".wav");
    	if(this.vbx_modifier.isDisabled()){
    		this.vbx_modifier.setDisable(false);
    	}
    	else{
    		this.vbx_modifier.setDisable(true);
    		
    	}

    }
    
    @FXML
    public void saveMapShop(MouseEvent event) {
            
    	
    	SerializerController.saveShopMap(map);
    	System.out.println(map);
    }

    @FXML
    public void insertGarment(MouseEvent event) {

    	ItemdetailsController itc = ItemdetailsController.getIstance();
    	
    	itc.setAdmin(true);
    	itc.setMode(0);
    	view.utils.Utils.newWindow( "/view/itemdetails/Itemdetails.fxml",itc);
    	
    }
    

    @FXML
    public void insertElement(MouseEvent event) {
    	
        
    	setCoord();
    	this.gridPane[x][y].getChildren().clear();
    	
    	
    	if(this.csb_element.getValue() == ShopElement.SHELF){
    	
    		map.setElementOnMap(x, y, ShopElement.SHELF);
    	this.gridPane[x][y].getChildren().add(new ImageView(new Image("shelf.png")));
    	
    	}else if(this.csb_element.getValue() == ShopElement.YOU_ARE_HERE){
    		
    		map.setElementOnMap(x, y, ShopElement.YOU_ARE_HERE);
    		this.gridPane[x][y].getChildren().add(new ImageView(new Image("URHere.png")));
    	
    	}else if(this.csb_element.getValue() == ShopElement.DOOR){
    		
    		map.setElementOnMap(x, y, ShopElement.DOOR);
    		this.gridPane[x][y].getChildren().add(new ImageView(new Image("door.png")));
    		
    	}else if(this.csb_element.getValue() == ShopElement.PC){
    		
    		map.setElementOnMap(x, y, ShopElement.PC);
    		this.gridPane[x][y].getChildren().add(new ImageView(new Image("pc.png")));
    		
    	}else if(this.csb_element.getValue() == ShopElement.CASH){
    		
    		map.setElementOnMap(x, y, ShopElement.CASH);
    		this.gridPane[x][y].getChildren().add(new ImageView(new Image("casse_pagamenti_2.jpg")));
    		
    	}else {
        	
        }
        
    	this.setAngleOfElement(x, y);
    	this.gridPane[x][y].setVisible(true);

    } 
    
    
    
    @FXML
    public void RotateElement(MouseEvent event) {
    	
    	
    	setCoord();
    	this.map.getShopMap()[x][y].modifyAngle();
    	this.setAngleOfElement(x, y);
    	

    }
    
    
    @FXML
    public void deleteElement(MouseEvent event) {
    	
    	setCoord();

    	this.gridPane[x][y].getChildren().clear();
    	this.gridPane[x][y].setVisible(false);
    	map.setElementOnMap(x, y, ShopElement.NONE);
    	map.setAngleElement(x, y, ANGLE_ZERO);
    	
    }
    
    
    private void clearFlb_list(){
    	
    	this.flp_list.getChildren().clear();
    }
    
    private void setCoord(){
    	
    	this.x = Integer.parseInt(this.txt_xcoord.getText())-1;
    	this.y = Integer.parseInt(this.txt_ycoord.getText())-1;
    }
    
    
    private void setAngleOfElement(int x, int y){
    	
    	this.gridPane[x][y].setRotate(this.map.getShopMap()[x][y].getAngle());
    	this.map.setAngleElement(x, y, this.map.getShopMap()[x][y].getAngle());
    	
    	
    }
    
}
