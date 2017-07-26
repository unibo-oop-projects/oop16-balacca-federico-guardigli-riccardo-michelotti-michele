package view.Sidebar;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;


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
    private void exit(ActionEvent event) {
        System.exit(0);
    }
    
}
