package model;

import java.io.Serializable;

public class IdCodeCounterImpl implements IdCodeCounter, Serializable {

	
		private long codeNum;
	
	    public IdCodeCounterImpl() {
			// TODO Auto-generated constructor stub
	    		this.codeNum=0;
		}

		@Override
		public long getCode() {	
			nextCode();
			return this.codeNum;		
		}
		
		public void nextCode() {
			this.codeNum++;
		}
	
	    

}
