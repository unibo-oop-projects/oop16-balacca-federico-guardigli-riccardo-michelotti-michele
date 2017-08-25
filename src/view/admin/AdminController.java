package view.admin;
import java.net.URL;
import java.util.ResourceBundle;

import com.jfoenix.controls.JFXButton;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import view.client.ClientController;
import view.itemdetails.ItemdetailsController;

public final class AdminController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private JFXButton btn_CreateShop;

    @FXML
    private JFXButton btn_AddGarment;

    @FXML
    private JFXButton btn_ChangeGarment;

    @FXML
    private JFXButton btn_RemoveGarment;
    
    @FXML
    private VBox vbox_menu;
    
    
    private static AdminController istance=null;
    
    private AdminController() {}

    public static AdminController getIstance() {
        synchronized (AdminController.class) {
            if(istance==null){
                    istance = new AdminController();
            }
        }
        return istance;
    }
    
    ClientController cc = ClientController.getIstance();
    ItemdetailsController ic = ItemdetailsController.getIstance();
    
    @FXML
    void initialize() {
    	view.utils.Utils.LoadSidebar(vbox_menu);

    }

    @FXML
    void AddGarment(MouseEvent event) {
    	ic.setAdmin(true);
    	ic.setMode(0);
    	view.utils.Utils.ChangeFxml(btn_AddGarment,"/view/itemdetails/Itemdetails.fxml",ic);
    }

    @FXML
    void ChangeGarment(MouseEvent event) {
    	cc.setAdmin(true);
    	cc.setMode(1);
    	view.utils.Utils.ChangeFxml(btn_AddGarment,"/view/client/Client.fxml",cc);
    }

    @FXML
    void CreateShop(MouseEvent event) {
    	System.err.println("not yet implemented");
    }

    @FXML
    void RemoveGarment(MouseEvent event) {
    	cc.setAdmin(true);
    	cc.setMode(0);
    	view.utils.Utils.ChangeFxml(btn_AddGarment,"/view/client/Client.fxml",cc);
    }
}
