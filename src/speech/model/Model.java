package speech.model;


import edu.cmu.sphinx.api.Configuration;
import edu.cmu.sphinx.api.LiveSpeechRecognizer;
import speech.controller.Controller;
import utils.Constants;
import utilities.TypeDress;
import view.filterbar.FilterBarController;
import view.speech.SpeechController;
import view.utils.Utils;
import utilities.TypeDress;
import utilities.Brand;
import utilities.DressSize;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TODO I COMMENTI LI CANCELLO QUANDO IL COLLEGAMENTO � A POSTO!!
//TODO quando è tutto a posto cancellare Sysout initili!!!!

// Use of the pattern Model/Controller for SpeechRecognition. 
//It will be connected to the principal view of the project
/**
 * The model implements the business logic.
 * Use of the singleton: it provides a single controller
 */

public class Model {
	private Configuration configuration;
	private LiveSpeechRecognizer jsgfRecognizer ;
	private LiveSpeechRecognizer lmRecognizer;
	private static Model instance;
	private boolean flag;
	
	//variables and constants for the RecognizePrice() method
	private static final int MINIMUM_PRICE=0;
	private static final int MAXIMUM_PRICE=100;
	private static final int MIN_RANGE=20;
	private static final int MAX_RANGE=80;
	private static final int RANGE=5;
	//inizial values
	double min=0;
	double high=100;
	
	//istance to the SpeechController, for doing the SpeechOutput 
	SpeechController sc=SpeechController.getIstance();
	FilterBarController types=FilterBarController.getIstance();
	
	/**
	 * method for creating the singleton at the first call
	 * @return instance
	 * @throws IOException
	 */
	public static Model getInstance() throws IOException{
		if(instance==null){
			instance=new Model();
		}
		return instance;

	}
	/**
	 * private constructor Model(), where all configurations are launched before the start of speechRecognition
	 * @throws IOException
	 */
	private Model() throws IOException{
		configuration = new Configuration();
		configuration.setAcousticModelPath(Constants.ACOUSTIC_MODEL);
		configuration.setDictionaryPath(Constants.DICTIONARY_PATH);
		configuration.setGrammarPath(Constants.GRAMMAR_PATH);
		configuration.setUseGrammar(true);

		configuration.setGrammarName("dialog");
		jsgfRecognizer =
				new LiveSpeechRecognizer(configuration);

		configuration.setUseGrammar(false);
		configuration.setLanguageModelPath(Constants.LANGUAGE_MODEL);
		lmRecognizer =
				new LiveSpeechRecognizer(configuration);
	}
	/**
	 * Start of the recognition, with the view of the principal menu
	 */
	public void startRecognition(){
		flag=true;
		jsgfRecognizer.startRecognition(true);	

		Runnable task = () -> { 	while (flag) {

			//it resets all the previous filters
			types.ResetFilters();
			//when it goes back to the principal menu the previous output is cancelled
			sc.ClearOutput();

			sc.SetOutput("--------------------------------\n");
			sc.SetOutput("Choose menu item:\n");
			sc.SetOutput("Shopping [with the salesperson]\n");
			sc.SetOutput("Discount:[new entries]\n");
			sc.SetOutput("Weather forecast\n");
			sc.SetOutput("Calculator\n");
			sc.SetOutput("Exit the program\n");
			sc.SetOutput("------------------------------\n");

			System.out.println("Choose menu item");
			System.out.println("Shopping [with the salesperson]");
			System.out.println("Discount:[new entries]");
			System.out.println("Weather forecast");
			System.out.println("Calculator");
			System.out.println("Exit the program");

			String utterance = jsgfRecognizer.getResult().getHypothesis();

			if (utterance.startsWith("exit")){
				sc.ClearOutput();
				sc.SetOutput("Speech Recognition exited");
				stopRecognition();
				break;
			}

			else if (utterance.equals("discount")) {
				jsgfRecognizer.stopRecognition();
				recognizeDiscount();
				jsgfRecognizer.startRecognition(true);
			}

			else if (utterance.equals("shopping")) {
				jsgfRecognizer.stopRecognition();
				recognizeShopping();
				jsgfRecognizer.startRecognition(true);
			}

			else if (utterance.endsWith("weather forecast")) {
				jsgfRecognizer.stopRecognition();
				recognizeWeather();
				jsgfRecognizer.startRecognition(true);
			}
			else if (utterance.equals("calculator")) {
				jsgfRecognizer.stopRecognition();
				recognizerCalculator();
				jsgfRecognizer.startRecognition(true);
			}
		}
		};

		// start the thread
		new Thread(task).start();
	}

	/**
	 * Stops recognition process until the call of another process
	 */
	public void stopRecognition(){
		flag=false;
		jsgfRecognizer.stopRecognition();
	}

	/**
	 * MACRO for the weather forecast
	 * a support for the method recognizeWeather()
	 * I use it for programming with lambdas
	 * @param actualWeather
	 * @param word
	 */
	public enum Weather {

		MONDAY ("Any rain or drizzle will die out in the morning and sunny spells will develop in the afternoon", "monday"),
		TUESDAY ("Rain will spread to the city overnight, heavy and persistent in places. Clouds will "
				+ "increase as the day goes on", "tuesday"),
		WEDNESDAY ("Torrential rain will spread to the city in the morning, a shower will spread in the afternoon ", "wednesday"),
		THURSDAY ("Will remain dry apart from perhaps a little drizzle in the morning ", "thursday"),
		FRIDAY (" Almost sunny with a mild temperature all day ", "friday"),
		SATURDAY ("Sunny and hot every day ", "saturday"),
		SUNDAY ("Sunny and hot every day ", "sunday");

		private final String actualWeather ;
		private String word;

		private Weather ( final String actualWeather, String word ){
			this.actualWeather = actualWeather ;
			this.word=word;
		}
		public String actualWeather (){
			return this.actualWeather ;
		}
		public String word(){
			return this.word;
		}

	}
	/**
	 * method for viewing a shop window with the trendiest clothes and their discounts
	 * @param recognizer
	 * @return void
	 */
	private void recognizeDiscount() {
		//the previous menu is cleared after a choise
		sc.ClearOutput();

		sc.SetOutput("Choose menu item:\n");
		sc.SetOutput("shop window (say 'shop')\n");
		sc.SetOutput("[discounts] in new entries (say 'discounts')\n");
		sc.SetOutput("back (say 'back' if you want to exit)\n");
		sc.SetOutput("--------------------------------------------\n");
		System.out.println("Choose menu item:");
		System.out.println("shop window (say 'shop')");   
		System.out.println("[discounts] in new entries (say 'discounts')");
		System.out.println("back");


		jsgfRecognizer.startRecognition(true);
		String utterance="";
		while (flag) {
			utterance = jsgfRecognizer.getResult().getHypothesis();
			if (utterance.equals("back")){
				//it turns to the principal menu and it clear the previous output
				break;
			}
			else if( utterance.equals("shop")){
				types.ResetFilters();
				//the previous menu of discount is cleared
				sc.SetOutput("The new entries:... End with 'back'\n");
				System.out.println("The new entries:... End with 'back'");
				//TODO si può mettere un collegamento che fa vedere i capi NON di marca
				//questo shop è da vedere con cosa si può collegare
				//TODO prova per Guardigli. é una enum ma nella finestra non si vede!
				//questo filtro è provvisorio
				types.setChb_filterbrand(Brand.ADIDAS);
			}

			else if(utterance.equals("discounts")){
				//reset previous filters
				types.ResetFilters();
				sc.SetOutput("New entries in discount: ... End with 'back'\n");
				System.out.println("New entries in discount: ... End with 'back'");
				//all items in discounts
				types.setCkb_sale(true);
			}
		}
		jsgfRecognizer.stopRecognition();
	}
	/**
	 * a method utility for recognizeShopping, where they discuss about the size
	 * Sometimes is hard to recognize 'large' , maybe for the pronunciation
	 * @param string that is a specific item I've choosen
	 * @return void
	 */
	private void recognizeSize(String string) {

		sc.SetOutput("What size/number would you want?\n");
		sc.SetOutput("Choose menu item:\n");
		sc.SetOutput("say 'small' (if you want a S size)\n");
		sc.SetOutput("say 'medium' (if you want a M size)\n");
		sc.SetOutput("say 'large' (if you want a L size\n");
		sc.SetOutput("say 'extra large' (if you want a XL size)\n");
		sc.SetOutput("say 'double extra large' (if you want a XXL size\n");
		sc.SetOutput("say 'Ok' (if the item is ok-> (with ok you continue to talk with me about it) or if you want to return to the principal menu\n");
		sc.SetOutput("------------------------------------------------------\n");
		System.out.println("What size/number would you want?");
		System.out.println("Choose menu item:");
		System.out.println("say 'small' (if you want a S size)");
		System.out.println("say 'medium' (if you want a M size)");
		System.out.println("say 'large' (if you want a L size");
		System.out.println("say 'extra large' (if you want a XL size");
		System.out.println("say 'double extra large' (if you want a XXL size");
		System.out.println("'Ok' (if the item is ok-> (with ok you continue to talk with me about it) or if you want to return to the principal menu");


		while (flag) {
			final String utterance = jsgfRecognizer.getResult().getHypothesis();
			List<String> sizes=new ArrayList<>();
			Arrays.asList(DressSize.values()).stream().forEach(x->sizes.add(x.word()));
			if(utterance.endsWith("ok")){
				sc.ClearOutput();
				sc.SetOutput("OK! You continue to talk with me about this\n");
				System.out.println("ok");
				System.out.println("Continue to talk with me about this");
				//con break vado in recognizePrice()
				break;
			}else{
				sizes.stream().forEach(x->{
					if(utterance.startsWith(x)){
						System.out.println(DressSize.getEnum(utterance));
						sc.SetOutput(utterance+"\n");
						//collegamento view
						types.setChb_filtersize(DressSize.getEnum(utterance));
					}
				});
			}
		}
	}
    // a private method for the method RecognizePrice()
	private void checkConditions(){
		if (min<MINIMUM_PRICE){
			min=MINIMUM_PRICE;
		}if(high>MAXIMUM_PRICE){
			high=MAXIMUM_PRICE;
		}if(high<MIN_RANGE){
			high=MIN_RANGE;
		}if(min>MAX_RANGE){
			min=MAX_RANGE;
		}
	}
	 // a private method for the method RecognizePrice()
	private boolean finish(){
		if(min==MINIMUM_PRICE && high==MIN_RANGE){
			sc.SetOutput("the least limit reached. Stop\n");
			return true;
		}
		if(min==MAX_RANGE && high==MAXIMUM_PRICE){
			sc.SetOutput("The bigger limit reached.Stop\n");
		}
		return false;
	}

	/**
	 * a method utility for recognizeShopping, when they discuss about the price
	 * @param string that is a specific item I've chosen
	 * @return void
	 */
	private void recognizePrice(String string){
		sc.ClearOutput();
		sc.SetOutput("The price is ok?\n");
		sc.SetOutput("Choose menu item\n");
		sc.SetOutput("say 'cheaper' (if you want to view cheaper clothes of the same type)\n");
		sc.SetOutput("say 'more expensive' (if you want to view more expensive clothes of the same type)\n");
		sc.SetOutput("say 'discount' (if you want to view clothes in discount of the same type)\n");
		sc.SetOutput("say 'yes' (if the item is ok-> (with 'yes' you continue to talk with me about it) or if you want to return to the principal menu\n");
		sc.SetOutput("--------------------------------------------------------------------------\n");
		System.out.println("The price is ok?");
		System.out.println("Choose menu item");
		System.out.println("'cheaper' (if you want to view cheaper clothes of the same type)");
		System.out.println("'more expensive' (if you want to view more expensive clothes of the same type)");
		System.out.println("'discount' (if you want to view clothes in discount of the same type)");
		System.out.println("'yes' (if the item is ok-> (with 'yes' you continue to talk with me about it) or if you want to return to the principal menu");

		String utterance= "";
		while (flag) {
			utterance = jsgfRecognizer.getResult().getHypothesis();
			if(utterance.startsWith("cheaper")){
				sc.SetOutput("Cheaper\n");
				finish();
				min=min-RANGE;
				high=high-RANGE;
				this.checkConditions();
				System.out.println("Cheaper");
				System.out.println("min is:" + min);
				System.out.println("max is:" + high);

				types.setSld_pricerange(min, high);
				
			}else if(utterance.startsWith("more expensive")){
				sc.SetOutput("more expensive\n");
				finish();
				System.out.println("more expensive");
				System.out.println("min is:" + min);
				System.out.println("max is:" + high);
				min=min+RANGE;
				high=high+RANGE;
				//it shows a range for more expensive
				this.checkConditions();
				
				types.setSld_pricerange(min, high);

			}else if(utterance.startsWith("discount")){
				sc.SetOutput("in discount\n");
				System.out.println("in discount");
				//it shows discounts in the item you're interested in
				types.setCkb_sale(true);
			}else if(utterance.endsWith("yes")){
				//la taglia va bene
				sc.ClearOutput();
				sc.SetOutput("YES!Say 'back' if you want to exit or change clothes,instead continue to talk with me about this\n");
				System.out.println("yes");
				System.out.println("Say 'back' if you want to exit or change clothes,instead continue to talk with me about this");
				//con break va in recognizeLike()
				break;
			}
			//collegamento 2 con gli altri sulla taglia
		}
	}
	/**
	 * a method utility for recognizeShopping(), when they finish the dialog
	 * @param string that is the specific item I've choosen
	 */

	private void recognizeLike(String string){
		sc.ClearOutput();
		sc.SetOutput("Would you want to try it?\n");
		sc.SetOutput(" Say 'ok' or 'no'\n");
		System.out.println("Would you want to try it?");
		System.out.println(" Say 'ok' or 'no'");
		String utterance= "";
		while (flag) {
			utterance = jsgfRecognizer.getResult().getHypothesis();
			if(utterance.startsWith("ok")){
				sc.ClearOutput();
				sc.SetOutput("The fitting rooms are at the end of the corridor, on the right\n");
				sc.SetOutput("You have to pay at the cash desk, they are at the end of the corridor, on the left\n");
				sc.SetOutput("Say 'back' if you want to view other items or exploring the menu item or exit\n");
				System.out.println("The fitting rooms are at the end of the corridor, on the right");
				System.out.println("You have to pay at the cash desk, they are at the end of the corridor, on the left");
				System.out.println("Say 'back' if you want to view other items or exploring the menu item or exit");
				break;
				//TODO dicendo no a volte mi ritorna size, bho
			}else if(utterance.endsWith("no")){
				sc.ClearOutput();
				sc.SetOutput("Say 'back' if you want to view other items or exit\n");
				System.out.println("Say back if you want to view other items or exit");
				//back to the principal menu
				//reset of the previous filters
				types.ResetFilters();
				break;
			}

		}
	}
	/**
	 * dialog with the salesperson, with other methods for discussing about the size, the price..
	 * ps: avoid uttering T-shirt, scarf ,skirt. They are contained in the SpeechRecognition vocabulary but the speechRecognition difficultly recognizes them
	 * Sometimes it can happen that it recognizes them, but it's more rarely. Maybe it could depends also from the pronunciation
	 *
	 */

	private void recognizeShopping() {
		sc.ClearOutput();
		sc.SetOutput("This is a shopping account voice menu\n");
		sc.SetOutput("Hello! What would you want?\n");
		sc.SetOutput("-------------------------------\n");
		sc.SetOutput("JERSEY, TSHIRT, UNDERSHIRT, TROUSERS\n");
		sc.SetOutput("JEANS, SKIRT, UNDERWEAR\n");
		sc.SetOutput("JACKET, HAT, SCARF\n");
		sc.SetOutput("SHOES, BOOTS, SANDALS, FLIP_FLOP, DRESS\n");
		sc.SetOutput("-------------------------------\n");
		sc.SetOutput("EXAMPLE: Say 'trousers'\n");
		sc.SetOutput("-------------------------------------\n");
		System.out.println("This is a shopping account voice menu");
		System.out.println("Hello! What would you want?");
		System.out.println("-------------------------------");
		System.out.println("JERSEY, TSHIRT, UNDERSHIRT, TROUSERS,");
		System.out.println("JEANS, SKIRT, LONGSKIRT, UNDERWEAR");
		System.out.println("JACKET, HAT, SCARF");
		System.out.println("SHOES, BOOTS, SANDALS, FLIP_FLOP, DRESS");
		System.out.println("-------------------------------");
		System.out.println("EXAMPLE: Say 'trousers'");


		List<String> clothes=new ArrayList<>();
		Arrays.asList(TypeDress.values()).stream().forEach(x->clothes.add(x.word()));

		jsgfRecognizer.startRecognition(true);
		/*String utterance= "";*/
		while (flag) {
			final String utterance = jsgfRecognizer.getResult().getHypothesis();

			if (utterance.endsWith("back")) {
				sc.SetOutput("back\n");
				sc.ClearOutput();
				//back to the principal menu
				break;										
			}else{
				clothes.stream().forEach(x->{
					if(utterance.startsWith(x)){
						sc.ClearOutput();
						sc.SetOutput(utterance+"\n");
						System.out.println(utterance);
						System.out.println(TypeDress.getEnum(utterance));
						//I pass to the view the item I've said
						types.setChb_filtertype(TypeDress.getEnum(utterance));
						//the dialog continues
						dialog(x);
					}
				});
			}
		}
		jsgfRecognizer.stopRecognition();      


	}
	/**
	 * a private method that allow you to continue the dialog
	 * @param string
	 */

	private void dialog(String string){
		//dialogue about the size
		recognizeSize(string);
		//dialogue about the price
		recognizePrice(string);
		//closing of the dialog
		recognizeLike(string);
	}

	/**
	 * A method that implements a calculator that executes, with voices commands, simple operations
	 * It could be useful for example if a customer wants to check if he/she has got enough money to buy what he/she have chosen
	 */
	private void recognizerCalculator() {
		sc.ClearOutput();
		sc.SetOutput("This is a ' very simple calculator' voice menu\n");
		sc.SetOutput("-------------------------------\n");
		sc.SetOutput("Example: say 'balance'\n");
		sc.SetOutput("Example: say 'withdraw zero point five'\n");
		sc.SetOutput("Example: say 'deposit one two three'\n");
		sc.SetOutput("Say 'back' to exit\n");
		sc.SetOutput("-------------------------------\n");
		System.out.println("This is a ' very simple calculator' voice menu");
		System.out.println("-------------------------------");
		System.out.println("Example: balance");
		System.out.println("Example: withdraw zero point five");
		System.out.println("Example: deposit one two three");
		System.out.println("Say 'back' to exit");
		System.out.println("-------------------------------\n");

		double savings = .0;
		jsgfRecognizer.startRecognition(true);
		String utterance="";
		while (flag) {
			utterance = jsgfRecognizer.getResult().getHypothesis();
			if (utterance.endsWith("back")) {
				sc.SetOutput("back");
				//it returns to the principal menu
				break;
			} else if (utterance.startsWith("deposit")) {
				double deposit = parseNumber(utterance.split("\\s"));
				savings += deposit;
				String string = String.valueOf(deposit);
				sc.SetOutput("Deposited:"+ string + "\n");
				System.out.println("Deposited:"+ string + "\n");
				System.out.format("Deposited: $%.2f\n", deposit);
			} else if (utterance.startsWith("withdraw")) {
				double withdraw = parseNumber(utterance.split("\\s"));
				savings -= withdraw;
				String string=String.valueOf(withdraw);
				sc.SetOutput("Withdrawn:"+ string + "\n");
				System.out.println("Withdrawn:"+ string + "\n");
				System.out.format("Withdrawn: $%.2f\n", withdraw);
			} else if (!utterance.endsWith("balance")) {
				System.out.println("Unrecognized command: " + utterance);
			}
			String string=String.valueOf(savings);
			sc.SetOutput("Your Savings: "+ string + "\n");
			System.out.println("Your Savings: "+ string + "\n");
			System.out.format("Your savings: $%.2f\n", savings);
		}

		jsgfRecognizer.stopRecognition();
	}
	/**
	 * a method that implements a weather forecast. You can say a day you are interested in for knowing the weather
	 */

	private void recognizeWeather() {
		sc.ClearOutput();
		sc.SetOutput("Say a day you are interested in! End with 'back'\n");
		sc.SetOutput("EXAMPLE: say 'friday'\n");
		sc.SetOutput("--------------------------------------------------\n");
		System.out.println("Say a day you are interested in! End with 'back'");
		Map<String,String> weather=new HashMap<>();
		Arrays.asList(Weather.values()).stream().forEach(x->weather.put(x.word(),x.actualWeather));
		jsgfRecognizer.startRecognition(true);

		while (flag) {
			final String utterance= jsgfRecognizer.getResult().getHypothesis();
			if (utterance.equals("back"))
				//returns to the principal menu, and it clears previous outputs
				break;
			else{
				weather.keySet().stream().forEach(x->{
					if(utterance.equals(x)){
						sc.SetOutput(weather.get(x)+ "\n");
						System.out.println(weather.get(x));
					}
				});
			}
		}

		jsgfRecognizer.stopRecognition();
	}
	private static final Map<String, Integer> DIGITS =
			new HashMap<String, Integer>();

	static {
		DIGITS.put("oh", 0);
		DIGITS.put("zero", 0);
		DIGITS.put("one", 1);
		DIGITS.put("two", 2);
		DIGITS.put("three", 3);
		DIGITS.put("four", 4);
		DIGITS.put("five", 5);
		DIGITS.put("six", 6);
		DIGITS.put("seven", 7);
		DIGITS.put("eight", 8);
		DIGITS.put("nine", 9);
	}
	/**
	 * method for using the numbers you say! It is an utility of recognizeCalculator()
	 * */
	private static double parseNumber(String[] tokens) {
		StringBuilder sb = new StringBuilder();

		for (int i = 1; i < tokens.length; ++i) {
			if (tokens[i].equals("point"))
				sb.append(".");
			else
				sb.append(DIGITS.get(tokens[i]));
		}

		return Double.parseDouble(sb.toString());
	}


}
