package view.Filterbar;

import java.net.URL;
import java.util.ResourceBundle;

import controller.TypeDress;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;

public class FilterBarController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ChoiceBox<TypeDress> ckb_filtertype;

    @FXML
    void initialize() {
    	ckb_filtertype.getItems().setAll(TypeDress.values());
    }
}
