package view.login;

import java.net.URL;
import java.util.ResourceBundle;

import com.jfoenix.controls.JFXButton;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import view.admin.AdminController;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;
    

    @FXML
    private JFXButton btn_login;
    
    @FXML
    private VBox vbox_menu;
    
    private static LoginController istance=null; //riferimento all' istanza

    private LoginController() {}//costruttore

    public static LoginController getIstance() {
            if(istance==null){
                    istance = new LoginController();
            }
            System.out.println("Istanza");
            return istance;
    }
    
    AdminController ac = AdminController.getIstance();
    
    

    @FXML
    void Login(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_login, "/view/admin/Admin.fxml",ac);

    }


    @FXML
    void initialize() {
    	view.utils.Utils.LoadSidebar(vbox_menu);
    }
}
