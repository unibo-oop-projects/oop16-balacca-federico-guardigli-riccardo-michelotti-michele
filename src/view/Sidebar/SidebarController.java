package view.Sidebar;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;


public class SidebarController {

    @FXML
    private JFXButton btn_admin;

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
    }

    @FXML
    void OpenAdmin(MouseEvent event) {

    }

    @FXML
    void OpenSettings(MouseEvent event) {

    }
    
}
