package view.speech;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class SpeechController {

    @FXML
    private TextArea txt_speech;
    
    private static SpeechController istance=null;
    
    private SpeechController() {}

    public static SpeechController getIstance() {
            if(istance==null){
                    istance = new SpeechController();
            }
            return istance;
    }
    
    
    public void SetOutput(String output){
    	txt_speech.insertText(txt_speech.getText().length(), output);
    }
    
    public void ClearOutput(){
    	txt_speech.clear();
    }

}
