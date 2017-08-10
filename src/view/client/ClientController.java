package view.client;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDialog;
import com.jfoenix.controls.JFXDialogLayout;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXTextField;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class ClientController {
	
    @FXML
    private ResourceBundle resources;
    
    @FXML
    private BorderPane client_container;
       
    @FXML
    private VBox vbox_menu;

    @FXML
    private ScrollPane client_scrollpane;

    @FXML
    private Label client_label;
    
    @FXML
    private Label lbl_title;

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
    private JFXButton btn_voice;
    
    private Boolean Admin=false;
    
    private int mode=0; // 0=delete 1=modify 
    
    @FXML
    void initialize() {
    	setup_fxmls();
    	icon_test();
    	if(Admin){
    		IsAdmin();
    	}
        
    }

	@FXML
    void Search(ActionEvent event) {
    	
    }
    
    @FXML
    void StartVoice(MouseEvent event) {
    	
    }
    
    void setup_fxmls(){
    	
    	view.utils.Utils.LoadSidebar(vbox_menu);
        
        BorderPane borderpane;
        try {
            borderpane = FXMLLoader.load(getClass().getResource("/view/filterbar/FilterBar.fxml"));
            client_filterbar.getChildren().add(borderpane);
        } catch (IOException e1) {
            e1.printStackTrace();
        }  
    }
    
    void IsAdmin() {
    	if(mode==0){
    		lbl_title.setText("ADMIN MODE (DELETE)");
    	}
    	if(mode==1){
    		lbl_title.setText("ADMIN MODE (MODIFY)");
    	}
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
                	
                	if(!Admin){
                	view.utils.Utils.NewWindow();
                	}
                	
                	if(Admin && mode==0){
                		Alert alert = new Alert(AlertType.CONFIRMATION);
                		alert.setTitle("DELETE ITEM");
                		alert.setHeaderText("You are about to delete NOME PRODOTTO");
                		alert.setContentText("Are you ok with this?");

                		Optional<ButtonType> result = alert.showAndWait();
                		if (result.get() == ButtonType.OK){
                		    //delete
                		}
                	}
                	
                	if(Admin && mode==1){
                		
                	}
                }
            });
        }
    }
	
}
