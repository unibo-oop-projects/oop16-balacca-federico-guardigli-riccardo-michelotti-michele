package speech.controller;

import java.io.IOException;

import speech.model.Speech_model;

/**
 * 
 *Controller, that implements the control logic. Use of the pattern singleton
 *
 */
//controller with pattern SINGLETON
public class Speech_controllerImpl implements Speech_controller {
	//enable the voice recognition
	public void enableVoiceRecognition(){
		model.startRecognition();
	}
	private static Speech_controllerImpl instance;
	private Speech_model model;
	private Speech_controllerImpl() throws IOException{

	}
	/**
	 * method for creating the singleton at the first call
	 * @return instance
	 * @throws IOException
	 */
	public static Speech_controllerImpl getInstance()  throws IOException{
		if(instance==null){
			instance=new Speech_controllerImpl();
		}
		return instance;
	}

	public void setModel(Speech_model model){
		this.model=model;
	}
}








