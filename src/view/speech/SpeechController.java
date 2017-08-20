package view.speech;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class SpeechController {

    @FXML
    private TextArea txt_speech;
    
    private static SpeechController istance=null; //riferimento all' istanza

    private SpeechController() {}//costruttore

    public static SpeechController getIstance() {
            if(istance==null){
                    istance = new SpeechController();
            }
            System.out.println("Istanza");
            return istance;
    }
    
    
    public void SetOutput(String output){
    	txt_speech.insertText(txt_speech.getText().length(), output);
    }
    
    public void ClearOutput(){
    	txt_speech.clear();
    }

}
