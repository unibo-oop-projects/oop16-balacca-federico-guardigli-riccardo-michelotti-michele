package view.filterbar;

import java.net.URL;
import java.util.LinkedList;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.concurrent.ThreadLocalRandom;

import org.controlsfx.control.RangeSlider;

import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXToggleButton;

import javafx.fxml.FXML;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import view.utils.Utils;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;


public class FilterBarController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;
    
    @FXML
    private FlowPane flp_advancedfilters;

    @FXML
    private RangeSlider sld_pricerange;

    @FXML
    private JFXCheckBox ckb_sale;

    @FXML
    private JFXComboBox<Brand> chb_filterbrand;

    @FXML
    private JFXComboBox<DressSize> chb_filtersize;

    @FXML
    private JFXComboBox<TypeDress> chb_filtertype;

    @FXML
    private JFXToggleButton tgl_filters;
    
    Random rand;
    
    @FXML
    void ToggleFilters(MouseEvent event) {
    	Utils.PlaySound("click"+ThreadLocalRandom.current().nextInt(1, 3 + 1)+".wav");
    	if(!flp_advancedfilters.isDisabled()){
    		flp_advancedfilters.setDisable(true);
    	}
    	else{
    		flp_advancedfilters.setDisable(false);
    		
    	}
    }

    @FXML
    void initialize() {
    	sld_pricerange.setLowValue(10);
    	sld_pricerange.setHighValue(50);
    	chb_filtertype.getItems().setAll(TypeDress.values());
    	chb_filtersize.getItems().setAll(DressSize.values());
    	chb_filterbrand.getItems().setAll(Brand.values());
    }
}
