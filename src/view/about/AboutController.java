package view.about;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class AboutController {
	
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private VBox vbox_menu;
    
    private static AboutController istance=null; //riferimento all' istanza

    private AboutController() {}//costruttore

    public static AboutController getIstance() {
            if(istance==null){
                    istance = new AboutController();
            }
            System.out.println("Istanza");
            return istance;
    }
    
    
    @FXML
    void initialize() {
    	view.utils.Utils.LoadSidebar(vbox_menu);

    }

}
