package view.shopcreator;

import java.util.concurrent.ThreadLocalRandom;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXToggleButton;
import com.sun.prism.paint.Color;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import view.about.AboutController;
import view.itemdetails.ItemdetailsController;
import view.utils.Utils;
import utilities.ShopElement;


public final class ShopCreatorController {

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
    private JFXButton btn_delete;
    
    @FXML
    private VBox vbx_modifier;
    
    @FXML
    private ChoiceBox<ShopElement> csb_element;
    
    private Pane[][] gridPane = new Pane[10][8];

    
    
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
    void initialize() {
    	
    	Utils.LoadSidebar(vbox_menu);
    	this.csb_element.getItems().addAll(ShopElement.values());
    	

    	
        for(int i = 0; i < 10; i++ ){
        	for(int j = 0; j < 8; j++){
            	
        		Pane pane = new Pane();
        		
            	pane.setVisible(false);
        		this.grd_shop.add(pane, i, j);
        		this.gridPane[i][j] = pane;
        	}
        }
    	
   
    			
    	

    }

    @FXML
    void activeEditor(MouseEvent event) {
    	
    	Utils.PlaySound("click"+ThreadLocalRandom.current().nextInt(1, 3 + 1)+".wav");
    	if(this.vbx_modifier.isDisabled()){
    		this.vbx_modifier.setDisable(false);
    	}
    	else{
    		this.vbx_modifier.setDisable(true);
    		
    	}

    }

    @FXML
    void insertGarment(MouseEvent event) {

    	ItemdetailsController itc = ItemdetailsController.getIstance();
    	
    	itc.setAdmin(true);
    	itc.setMode(0);
    	view.utils.Utils.NewWindow( "/view/itemdetails/Itemdetails.fxml",itc);
    	
    }
    

    @FXML
    void insertShelf(MouseEvent event) {
    	
    	/*Pane pane = new Pane();

    	pane.setStyle("-fx-background-color: #09c");
    	pane.setVisible(true);
    	
    	*/
    	if(this.csb_element.getValue() == ShopElement.SHELF){
    	//this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].setStyle("-fx-background-color: #09c");
    	this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].getChildren().add(new ImageView(new Image("shelf.png")));
    	
    	}else if(this.csb_element.getValue() == ShopElement.YOU_ARE_HERE){
    		//this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].setStyle("-fx-background-color: #A9C");
    		
    		this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].getChildren().add(new ImageView(new Image("URHere.png")));
    	
    	}else if(this.csb_element.getValue() == ShopElement.DOOR){
    		this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].getChildren().add(new ImageView(new Image("door.png")));
    		
    	}else if(this.csb_element.getValue() == ShopElement.PC){
    		this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].getChildren().add(new ImageView(new Image("pc.png")));
    		
    	}else if(this.csb_element.getValue() == ShopElement.CASH){
    		this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].getChildren().add(new ImageView(new Image("casse_pagamenti_2.jpg")));
    		
    	}else {
        	
        }

    	this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].setVisible(true);

    } 
    @FXML
    void deleteShelf(MouseEvent event) {

    	this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].getChildren().clear();
    	this.gridPane[Integer.parseInt(this.txt_xcoord.getText())-1][Integer.parseInt(this.txt_ycoord.getText())-1].setVisible(false);
    	
    }
    
    
    
    
	
}
