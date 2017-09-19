package speech.controller;

import java.io.IOException;

import speech.model.SpeechModel;

/**
 * 
 *Controller, that implements the control logic. Use of the pattern singleton
 *
 */
//controller with pattern SINGLETON
public class SpeechControllerImpl implements SpeechController {
	//enable the voice recognition
	public void enableVoiceRecognition(){
		model.startRecognition();
	}
	private static SpeechControllerImpl instance;
	private SpeechModel model;
	private SpeechControllerImpl() throws IOException{

	}
	/**
	 * method for creating the singleton at the first call
	 * @return instance
	 * @throws IOException
	 */
	public static SpeechControllerImpl getInstance()  throws IOException{
		if(instance==null){
			instance=new SpeechControllerImpl();
		}
		return instance;
	}

	public void setModel(SpeechModel model){
		this.model=model;
	}
}








