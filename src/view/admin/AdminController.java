package view.admin;
import com.jfoenix.controls.JFXButton;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

public class AdminController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private JFXButton btn_CreateShop;

    @FXML
    private JFXButton btn_AddGarment;

    @FXML
    private JFXButton btn_ChangeGarment;

    @FXML
    private JFXButton btn_RemoveGarment;
    
    @FXML
    private VBox vbox_menu;

    @FXML
    void AddGarment(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_AddGarment,"/view/itemdetails/Itemdetails.fxml");
    }

    @FXML
    void ChangeGarment(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_AddGarment,"/view/client/Client.fxml");
    }

    @FXML
    void CreateShop(MouseEvent event) {

    }

    @FXML
    void RemoveGarment(MouseEvent event) {
    	view.utils.Utils.ChangeFxml(btn_AddGarment,"/view/client/Client.fxml");
    }

    @FXML
    void initialize() {
    	view.utils.Utils.LoadSidebar(vbox_menu);

    }
}
