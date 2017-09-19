package speech.controller;

import speech.model.Speech_model;

public interface Speech_controller {
	
	//it calls the model and enables the recognition
	void enableVoiceRecognition();
	
	void setModel(Speech_model model);

}
