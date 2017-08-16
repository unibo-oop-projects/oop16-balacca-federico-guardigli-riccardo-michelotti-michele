package view.utils;

import java.io.IOException;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public final class Utils {
	
	private static boolean IsSpeechOpen = false;
	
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
	
	public final static void NewWindow(String FxmlFile){
		try {
			if(FxmlFile.contains("Speech")){
				if(IsSpeechOpen){
					return;
				}
			}
			FXMLLoader fxmlLoader = new FXMLLoader(Utils.class.getResource(FxmlFile));
            Parent root1 = (Parent) fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root1));  
            stage.resizableProperty().setValue(Boolean.FALSE);
            stage.show();
            if(FxmlFile.contains("Speech")){
            	IsSpeechOpen=true;
            }
            
            stage.setOnCloseRequest(new EventHandler<WindowEvent>() {
                public void handle(WindowEvent we) {
                    if(FxmlFile.contains("Speech")){
                    	IsSpeechOpen=false; 
                    	Utils.PlaySound("SpeechOff.wav");
                    	
                    }
                }
            });        
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public final static void LoadSidebar(Node menu){
        VBox box;
        try {
            box = FXMLLoader.load(Utils.class.getResource("/view/menu/Menu.fxml"));
            ((Pane) menu).getChildren().setAll(box);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
	}
	
	public final static void PlaySound(String file){
		AudioClip audio = new AudioClip(Utils.class.getResource("/"+file).toString());
		audio.play();
	}
	
	public final static void BlurNodes(Node node, GaussianBlur blur) {
		node.setEffect(blur);
		if(node instanceof Parent) {
			Parent parent = (Parent) node;
			ObservableList<Node> children = parent.getChildrenUnmodifiable();
			for(Node child : children){
				BlurNodes(child, blur);
			}
		}
	}

}
