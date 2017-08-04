package view.Client;

import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.transitions.hamburger.HamburgerBasicCloseTransition;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    private JFXTextField client_txtbox;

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
    	setup_fxmls();
    	icon_test();
        
    }
    
    @FXML
    void client_txtbox_enter(ActionEvent event) {
    	
    }
    
    void setup_fxmls(){
    	
        VBox box;
        try {
            box = FXMLLoader.load(getClass().getResource("../Sidebar/Sidebar.fxml"));
            client_drawer.setSidePane(box);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        
        BorderPane borderpane;
        try {
            borderpane = FXMLLoader.load(getClass().getResource("../Filterbar/FilterBar.fxml"));
            client_filterbar.getChildren().add(borderpane);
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
    
    void icon_test(){
    	
    	List<String> list = new LinkedList<String>();
    	
    	list.add("tshirt.png");
    	list.add("hat.png");
    	list.add("shoes.png");
    	list.add("trousers.png");
    	
    	Random rand = new Random();
    	
    	
        client_flowpane.setVgap(20);
        client_flowpane.setHgap(20);
        
        for(int i=0;i<40;i++)
        {
        	
	        ImageView icon1;
			icon1 = new ImageView(new Image(list.get(rand.nextInt(list.size())),true));
	        icon1.setCache(true);
	        icon1.setFitHeight(150);
	        icon1.setFitWidth(150);
	        icon1.setPreserveRatio(true);
	        icon1.setSmooth(true);
	        
	        Label label = new Label("NOME PRODOTTO\nPREZZO PRODOTTO");
	        label.setGraphic(icon1);
	        label.setContentDisplay(ContentDisplay.TOP);
	        
	        client_flowpane.getChildren().add(label);
	        
	        label.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent event) {
                	System.out.println("You clicked");
                }
            });
        }
    }
	
}
