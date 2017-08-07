package view.Login;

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

    }


    @FXML
    void initialize() {
        VBox box;
        try {
            box = FXMLLoader.load(getClass().getResource("../Menu/Menu.fxml"));
            vbox_menu.getChildren().setAll(box);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        
    	

    }
}
