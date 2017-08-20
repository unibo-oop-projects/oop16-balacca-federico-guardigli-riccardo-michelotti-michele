package view.shopcreator;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXToggleButton;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;


public class ShopCreatorController {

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
    
    
    private static ShopCreatorController istance=null; //riferimento all' istanza

    private ShopCreatorController() {}//costruttore

    public static ShopCreatorController getIstance() {
            if(istance==null){
                    istance = new ShopCreatorController();
            }
            return istance;
    }

    
    @FXML
    void initialize() {
    	
    	
    		
    			
    	

    }

    @FXML
    void activeEditor(MouseEvent event) {

    }

    @FXML
    void insertGarment(MouseEvent event) {

    }
    
    
	
}
