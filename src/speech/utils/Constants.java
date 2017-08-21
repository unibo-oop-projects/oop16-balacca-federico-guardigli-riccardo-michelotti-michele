package speech.utils;

/**
 * An utility class where there are included important file,
 *  the dictionary, the acoustic model, a grammar(dialog.gram, which was created by me) 
 *  and a language model
 *
 */
public class Constants {
	public static final String ACOUSTIC_MODEL =
			"resource:/edu/cmu/sphinx/models/en-us/en-us";
	public static final String DICTIONARY_PATH =
			"resource:/edu/cmu/sphinx/models/en-us/cmudict-en-us.dict";
	/*"clothes.dic";*/
	/**
	 * dialog.gram is a grammar file which I created in support at the speech recognition, where commands are expressed
	 * It is situated in cmu.sphinx.demo.dialog
	 */
	public static final String GRAMMAR_PATH =
			"resource:/edu/cmu/sphinx/demo/dialog";
	public static final String LANGUAGE_MODEL =
			/*"clothes.lm";*/
			//"resource:/edu/cmu/sphinx/models/en-us/en-us.lm.bin";
			"resource:/edu/cmu/sphinx/demo/dialog/weather.lm";
}
