package view.utils;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public final class Utils {
	
	public final static void ChangeFxml(Node node,String FxmlFile){
		try {
		    Stage stage=(Stage) node.getScene().getWindow();
		    Parent root = FXMLLoader.load(view.utils.Utils.class.getResource(FxmlFile));
		    Scene scene = new Scene(root);
		    stage.setScene(scene);
		    stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }
	
	public final static void NewWindow(){
		try {
        	FXMLLoader fxmlLoader = new FXMLLoader(view.utils.Utils.class.getResource("/view/itemdetails/itemdetails.fxml"));
            Parent root1 = (Parent) fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root1));  
            stage.resizableProperty().setValue(Boolean.FALSE);
            stage.show();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public final static void LoadSidebar(Node menu){
        VBox box;
        try {
            box = FXMLLoader.load(view.utils.Utils.class.getResource("/view/Menu/Menu.fxml"));
            ((Pane) menu).getChildren().setAll(box);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
	}

}
