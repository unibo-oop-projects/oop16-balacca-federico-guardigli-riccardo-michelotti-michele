package view.Sidebar;

import java.io.IOException;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


public class SidebarController {

    @FXML
    private JFXButton btn_admin;
    
    @FXML
    private JFXButton btn_menu;

    @FXML
    private JFXButton btn_settings;

    @FXML
    private JFXButton btn_about;

    @FXML
    private JFXButton btn_quit;
    
    @FXML
    void initialize() {
    	
    }
    
    @FXML
    void Exit(MouseEvent event) {
    	System.exit(0);
    }

    @FXML
    void OpenAbout(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_about,"/view/about/about.fxml");
    }

    @FXML
    void OpenAdmin(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_about,"/view/Login/Login.fxml");

    }
    
    @FXML
    void OpenMenu(ActionEvent event) {
    	view.utils.Utils.ChangeFxml(btn_about,"/view/Client/Client.fxml");
    }

    @FXML
    void OpenSettings(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_about,"/view/Itemdetails/Itemdetails.fxml");

    }
    
}
