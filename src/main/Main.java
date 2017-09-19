package main;
	
import java.io.File;
import java.io.IOException;

import controller.ControllerImpl;
import controller.SerializerController;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import speech.controller.Speech_controller;
import speech.controller.Speech_controllerImpl;
import speech.model.Speech_model;
import speech.model.Speech_modelImpl;
import view.client.ClientController;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;


public class Main extends Application {
	@Override
	public void start(final Stage primaryStage) {
		
		SerializerController.stampa();
		try {
			//a thread for starting the SpeechRecognition
			new Thread(new Runnable() {
			     public void run() {
						try {
							final Speech_model model = Speech_modelImpl.getInstance();
							final Speech_controller controller= Speech_controllerImpl.getInstance();
							controller.setModel(model);
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
			     }
			}).start();
			ControllerImpl ci = ControllerImpl.getIstance();
			ci.loadShop();
			ClientController cc = ClientController.getIstance();
			final FXMLLoader loader = new FXMLLoader();
		    loader.setController(cc);
		    loader.setLocation(view.utils.Utils.class.getResource("/view/client/Client.fxml"));
		    final Parent root = (Parent) loader.load();
			final Scene scene = new Scene(root,800,600);
			primaryStage.setScene(scene);
			primaryStage.setMinWidth(810);
			primaryStage.setMinHeight(610);
			primaryStage.setTitle("ShopAssistant");
			Thread.sleep(3000);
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
		
		System.out.println(File.separator);
		launch(args);
	}
}