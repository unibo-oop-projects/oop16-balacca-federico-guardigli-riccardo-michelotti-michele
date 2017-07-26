package view.Client;

import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;


public class ClientController {
	
    @FXML
    private ResourceBundle resources;
    
    @FXML
    private BorderPane client_container;

    @FXML
    private ScrollPane client_scrollpane;

    @FXML
    private Label client_label;

    @FXML
    private BorderPane client_toppane;

    @FXML
    private TextField client_txtbox;

    @FXML
    private JFXHamburger client_hamburger;

    @FXML
    private JFXDrawer client_drawer;
    

    @FXML
    private FlowPane client_filterbar;


    @FXML
    private FlowPane client_flowpane;
    
    @FXML
    void initialize() {
    	
    }
    
    @FXML
    void client_txtbox_enter(ActionEvent event) {
    	
    }
	
}
