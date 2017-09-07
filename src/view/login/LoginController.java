package view.login;

import java.net.URL;
import java.util.ResourceBundle;

import com.jfoenix.controls.JFXButton;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import view.shopcreator.ShopCreatorController;

public final class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;
    
    @FXML
    private JFXButton btn_login;
    
    @FXML
    private VBox vbox_menu;
    
    private static LoginController istance=null;

    private LoginController() {}

    public static LoginController getIstance() {
        synchronized (LoginController.class) {
            if(istance==null){
                    istance = new LoginController();
            }
        }
        return istance;
    }
    

    ShopCreatorController scc = ShopCreatorController.getIstance();
    
    @FXML
    void initialize() {
    	view.utils.Utils.loadSidebar(vbox_menu);
    }
    
    @FXML
    void login(MouseEvent event) {
    	view.utils.Utils.changeFxml(btn_login, "/view/shopcreator/ShopCreator.fxml",scc);

    }
}
