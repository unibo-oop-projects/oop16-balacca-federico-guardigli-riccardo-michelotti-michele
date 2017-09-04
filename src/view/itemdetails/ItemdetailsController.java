package view.itemdetails;
import java.net.URL;
import java.util.ResourceBundle;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;

import controller.ControllerImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import view.utils.Utils;

public final class ItemdetailsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;
    
    @FXML
    private BorderPane borderpane_itemdetail;
    
    @FXML
    private ImageView img_item;

    @FXML
    private Label lbl_title;
    
    @FXML
    private Label lbl_url;

    @FXML
    private JFXTextField txt_url;

    @FXML
    private JFXTextField txt_name;

    @FXML
    private JFXTextField txt_price;

    @FXML
    private JFXComboBox<DressSize> chb_size;

    @FXML
    private JFXComboBox<Brand> chb_brand;

    @FXML
    private JFXComboBox<TypeDress> chb_type;

    @FXML
    private JFXTextField txt_shelf;

    @FXML
    private JFXCheckBox chk_discount;
    
    @FXML
    private JFXButton btn_form;

    @FXML
    private VBox vbox_menu;
    
    private Boolean Admin=false;
    
    private int mode = 0; //0 : add   1 : change
    
    private ControllerImpl ci = ControllerImpl.getIstance();
    
	private static ItemdetailsController istance=null; //riferimento all' istanza

    private ItemdetailsController() {}//costruttore

    public static ItemdetailsController getIstance() {
        synchronized (ItemdetailsController.class) {
            if(istance==null){
                    istance = new ItemdetailsController();
            }
        }
        return istance;
    }

    @FXML
    void initialize() {
    	if(Admin) {
    		IsAdmin();
    	}
    	chb_type.getItems().setAll(TypeDress.values());
    	chb_size.getItems().setAll(DressSize.values());
    	chb_brand.getItems().setAll(Brand.values());
    }
    
    @FXML
    void SendForm(MouseEvent event) {
        if(mode==0) {
            ci.createGarment(txt_name.getText(),Double.parseDouble(txt_price.getText()), Brand.ADIDAS/*chb_brand.getValue()*/,
                    chk_discount.isSelected(), Integer.parseInt(txt_shelf.getText()), TypeDress.TSHIRT /*chb_type.getValue()*/,
                    txt_url.getText(), DressSize.M/*chb_size.getValue()*/);
        }
        if(mode==1) {
           /* ci.modifyGarment(num,txt_name.toString(), Double.parseDouble(txt_price.toString()), chb_brand.getValue(),
                    chk_discount.isSelected(), Integer.parseInt(txt_shelf.toString()), chb_type.getValue(),
                    txt_url.toString(), chb_size.getValue());*/
        }
    }
    
    @FXML
    void UpdateImage(ActionEvent event) {
    	try{
    		img_item.setImage(new Image(txt_url.getText()));
    	}catch (Exception e) {
    		Alert alert = new Alert(AlertType.ERROR);
    		alert.setTitle("Error");
    		alert.setHeaderText("ERROR");
    		alert.setContentText("The URL that you submitted is wrong or the resource was not found");
    		alert.show();
    		Utils.PlaySound("error.wav");
		}
    }

    
     void IsAdmin(){
    	lbl_url.setOpacity(1);
    	txt_url.setOpacity(1);
    	txt_url.setEditable(true);
    	txt_url.setDisable(false);
    	txt_name.setEditable(true);
    	txt_name.setDisable(false);
    	txt_price.setEditable(true);
    	txt_price.setDisable(false);
    	chb_size.setEditable(true);
    	chb_size.setDisable(false);
    	chb_brand.setEditable(true);
    	chb_brand.setDisable(false);
    	chb_type.setEditable(true);
    	chb_type.setDisable(false);
    	txt_shelf.setEditable(true);
    	txt_shelf.setDisable(false);
    	chk_discount.setDisable(false);
    	btn_form.setOpacity(1);
    	btn_form.setDisable(false);
    	
    }

     public void setImg_item(String url) {
         img_item.setImage(new Image(url));
     }

	public void setLbl_title(String title) {
		lbl_title.setText(title);
	}

	public void setTxt_name(String name) {
		txt_name.setText(name);
	}

	public void setTxt_price(String price) {
		txt_price.setText(price);
	}

	public void setChb_size(DressSize size) {
		chb_size.setValue(size);
	}

	public void setChb_brand(Brand brand) {
		this.chb_brand.setValue(brand);
	}
	
	public void setChb_type(TypeDress color) {
		chb_type.setValue(color);
	}

	public void setTxt_shelf(String value) {
		txt_shelf.setText(value);
	}

	public void setChk_discount(Boolean value) {
		chk_discount.setSelected(value);
	}

	public void setAdmin(Boolean admin) {
		Admin = admin;
	}
	
    public void setMode(int val) {
		mode = val;
	}

}
