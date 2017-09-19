package speech.controller;

import speech.model.SpeechModel;

public interface SpeechController {
	
	//it calls the model and enables the recognition
	void enableVoiceRecognition();
	
	void setModel(SpeechModel model);

}
