package speech.model;

import java.io.IOException;

public interface Speech_model {
	
	/**
	 * Start of the recognition, with the view of the principal menu
	 */
	void startRecognition();
	
	/**
	 * Stops recognition process until the call of another process
	 */
	void stopRecognition();
	
	/**
	 * method for viewing a shop window with no brand clothes or discounts
	 * @param recognizer
	 * @return void
	 */
	void recognizeDiscount();
	
	/**
	 * it implements a dialog with the salesperson, with other private methods for discussing about the size(recognizeSize()),
	 * the price(recognizeSize()), likes(RecognizeLike())..
	 * ps: avoid uttering T-shirt, scarf ,skirt. They are contained in the SpeechRecognition vocabulary but the speechRecognition difficultly recognizes them
	 * Sometimes it can happen that it recognizes them, but it's more rarely. Maybe it could depends also from the pronunciation
	 *
	 */
	void recognizeShopping();
	
	
	/**
	 * a method that implements a real weather forecast. You can say a day you are interested in for knowing the weather
	 * Sometimes thursay and sunday are hard to be recognized, maybe for my pronunciation
	 */
	void recognizeWeather();
	
	/**
	 * a method that implements a real weather forecast. You can say a day you are interested in for knowing the weather
	 * Sometimes thursay and sunday are hard to be recognized, maybe for my pronunciation
	 */
	void recognizerCalculator();




}
