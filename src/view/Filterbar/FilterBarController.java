package view.Filterbar;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;

public class FilterBarController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ChoiceBox<?> ckb_orderby;

    @FXML
    void initialize() {
        
        ChoiceBox<?> ckb_filterby = new ChoiceBox(FXCollections.observableArrayList(
                "First", "Second", "Third")
            );

    }
}
