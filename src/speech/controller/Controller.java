package speech.controller;

import java.io.IOException;

import speech.model.Model;

/**
 * 
 *Controller, that implements the control logic. Use of the pattern singleton
 *
 */
//controller con pattern SINGLETON
public class Controller {
	//enable the voice recognition
	public void enableVoiceRecognition(){
		//da cambiare
		/*while(model==null){
			
		}*/
		model.startRecognition();
	}
	//disable the voice Recognition
	/*public void disableVoiceRecognition(){
		model.stopRecognition();
	}*/
	private static Controller instance;
	private Model model;
	private Controller() throws IOException{

	}
	/**
	 * method for creating the singleton at the first call
	 * @return instance
	 * @throws IOException
	 */
	public static Controller getInstance()  throws IOException{
		if(instance==null){
			instance=new Controller();
		}
		return instance;
	}

	public void setModel(Model model){
		this.model=model;
	}
}








