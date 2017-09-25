package main;

import java.awt.SplashScreen;
import controller.ControllerImpl;
import controller.SerializerController;
import javafx.stage.Stage;
import speech.controller.Speech_Controller;
import speech.controller.Speech_ControllerImpl;
import speech.model.SpeechModel;
import speech.model.SpeechModelImpl;

public class Preloader extends javafx.application.Preloader{

    @Override
    public void start(Stage primaryStage) throws Exception {
        ControllerImpl ci = ControllerImpl.getIstance();
        
        SerializerController.stampa();
        ci.loadShop();
        final SpeechModel model = SpeechModelImpl.getInstance();
        final Speech_Controller controller= Speech_ControllerImpl.getInstance();
        controller.setModel(model);
        //SplashScreen splash = SplashScreen.getSplashScreen();
        //splash.close();
        
    }
}
