package view.Client;

import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.transitions.hamburger.HamburgerBasicCloseTransition;

import java.io.IOException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;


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
        VBox box;
        try {
            box = FXMLLoader.load(getClass().getResource("../Sidebar/Sidebar.fxml"));
            client_drawer.setSidePane(box);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        
        FlowPane flowpane;
        try {
            flowpane = FXMLLoader.load(getClass().getResource("../Filterbar/FilterBar.fxml"));
            client_filterbar.getChildren().add(flowpane);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        
        HamburgerBasicCloseTransition transition = new HamburgerBasicCloseTransition(client_hamburger);
        transition.setRate(-1);
        client_hamburger.addEventHandler(MouseEvent.MOUSE_PRESSED,(e)->{
            transition.setRate(transition.getRate()*-1);
            transition.play();
            if(client_drawer.isShown()){
                client_drawer.close();
            }
            else{        
                client_drawer.open();
            }
        });
    }
    
    @FXML
    void client_txtbox_enter(ActionEvent event) {
    	
    }
	
}
