package view.Filterbar;

import java.net.URL;
import java.util.ResourceBundle;

import org.controlsfx.control.RangeSlider;

import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXToggleButton;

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
    private RangeSlider sld_pricerange;

    @FXML
    private JFXCheckBox ckb_sale;

    @FXML
    private JFXComboBox<?> chb_filterbrand;

    @FXML
    private JFXComboBox<?> chb_filtersize;

    @FXML
    private JFXComboBox<TypeDress> chb_filtertype;

    @FXML
    private JFXToggleButton tgl_filters;

    @FXML
    void initialize() {
    	sld_pricerange.setLowValue(10);
    	sld_pricerange.setHighValue(50);
    	chb_filtertype.getItems().setAll(TypeDress.values());
    }
}
