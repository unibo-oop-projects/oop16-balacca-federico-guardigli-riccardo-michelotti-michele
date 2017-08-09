package view.login;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.jfoenix.controls.JFXButton;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;
    

    @FXML
    private JFXButton btn_login;
    
    @FXML
    private VBox vbox_menu;

    @FXML
    void Login(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_login, "/view/admin/Admin.fxml");

    }


    @FXML
    void initialize() {
    	view.utils.Utils.LoadSidebar(vbox_menu);
    }
}
