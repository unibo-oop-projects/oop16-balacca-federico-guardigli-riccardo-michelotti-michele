package view.shopcreator;

import java.util.concurrent.ThreadLocalRandom;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXToggleButton;
import controller.ControllerImpl;
import controller.MapControllerImpl;
import controller.SerializerController;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import model.ShopImpl;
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
    private ChoiceBox<String> chb_shelfs;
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
    ShopImpl shop = ShopImpl.getIstance();
    MapControllerImpl manager = MapControllerImpl.getIstance();
    UsrGListImpl flowPane = UsrGListImpl.getIstance();
    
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
    	chbSHelfSet();
    	deserializeMap();
    	manager.loadMap(gridPane, grd_shop, map);    	   
    	flowPane.garmentListView(ci.getGarmentList(), flp_list);	
    	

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
    
    
    public void deserializeMap(){
    	
    	this.map = SerializerController.loadShopMap(map);
    }
    
    
    @FXML
    public void saveMapShop(MouseEvent event) {
                	
    	SerializerController.saveShopMap(map);
    	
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
    	manager.addNewElement(x, y, csb_element.getValue(), gridPane, map);
    	this.manager.setAngleOfElement(x, y, gridPane, map);
    	this.gridPane[x][y].setVisible(true);

    } 
        
    
    @FXML
    public void RotateElement(MouseEvent event) {
    	    	
    	setCoord();
    	this.map.getShopMap()[x][y].modifyAngle();
    	this.manager.setAngleOfElement(x, y, gridPane, map);
    	

    }
    
    
    @FXML
    public void deleteElement(MouseEvent event) {
    	
    	setCoord();
    	this.manager.deleteElementOnMap(x, y, gridPane, map);
    	
    }
    
    
    public FlowPane getFlp_list(){
	   
	   return this.flp_list;
   }
    
    
    private void setCoord(){
    	
    	this.x = Integer.parseInt(this.txt_xcoord.getText())-1;
    	this.y = Integer.parseInt(this.txt_ycoord.getText())-1;
    }
       
    
    private void insertShelfNum(String num){
    	
    	this.chb_shelfs.getItems().add(num);
    }
    
    
    private void chbSHelfSet(){
    	
    	for(int i = 0; i > shop.getListofShelfs().size();i++){
    		
    		insertShelfNum(Integer.toString(i));
    	}
    	
    }
    
}





