package view.speech;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public final class SpeechController {

    @FXML
    private TextArea txt_speech;
    
    private static SpeechController istance=null;
    
    private SpeechController() {}

    public static SpeechController getIstance() {
        synchronized (SpeechController.class) {
            if(istance==null){
                    istance = new SpeechController();
            }
        }
        return istance;
    }
    
    
    public void setOutput(String output){
    	txt_speech.appendText(output);
    }
    
    public void clearOutput(){
    	txt_speech.clear();
    }

}
