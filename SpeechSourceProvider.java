/*
 * Copyright 2013 Carnegie Mellon University.
 * Portions Copyright 2004 Sun Microsystems, Inc.
 * Portions Copyright 2004 Mitsubishi Electric Research Laboratories.
 * All Rights Reserved.  Use is subject to license terms.
 *
 * See the file "license.terms" for information on usage and
 * redistribution of this file, and for a DISCLAIMER OF ALL
 * WARRANTIES.
 */

package edu.cmu.sphinx.api;


public class SpeechSourceProvider {
	 
    
	 public static final Microphone mic = new Microphone(16000, 16, true, false);
	 public static final Microphone ciao=new Microphone(0,0,false,false);
	   public Microphone getMicrophone() {
	        return mic;
	    if(SpeechSourceProvider.Microphone==null){
	    	return ciao;
	    }
}
