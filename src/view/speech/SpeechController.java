package view.speech;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.stage.WindowEvent;

public class SpeechController {

    @FXML
    private TextArea txt_speech;
    
    void SetOutput(String output){
    	txt_speech.insertText(txt_speech.getText().length(), output);
    }
    
    void ClearOutput(){
    	txt_speech.clear();
    }

}
