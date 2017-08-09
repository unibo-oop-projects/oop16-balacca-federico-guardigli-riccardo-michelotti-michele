package view.itemdetails;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class ItemdetailsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private VBox vbox_menu;

    @FXML
    void initialize() {
    	view.utils.Utils.LoadSidebar(vbox_menu);

    }
}
