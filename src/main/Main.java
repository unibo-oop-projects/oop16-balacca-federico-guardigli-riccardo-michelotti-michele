package main;
	
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import view.client.ClientController;
import view.utils.Utils;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			ClientController cc = ClientController.getIstance();
			FXMLLoader loader = new FXMLLoader();
		    loader.setController(cc);
		    loader.setLocation(view.utils.Utils.class.getResource("/view/client/Client.fxml"));
		    Parent root = (Parent) loader.load();
			Scene scene = new Scene(root,800,600);
			primaryStage.setScene(scene);
			primaryStage.setMinWidth(810);
			primaryStage.setMinHeight(610);
			primaryStage.setTitle("ShopAssistant");
			primaryStage.show();
			
			primaryStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
                public void handle(WindowEvent we) {
                	Platform.exit();
                }
            });        
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
