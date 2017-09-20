package model;

import java.io.Serializable;

public class shelfCodeCounterImpl implements shelfCodeCounter, Serializable{

	private int codeNum;
	
    public shelfCodeCounterImpl() {
		// TODO Auto-generated constructor stub
    		this.codeNum=0;
	}

	@Override
	public int getCode() {	
		nextCode();
		return this.codeNum;		
	}
	
	public void nextCode() {
		this.codeNum++;
	}

}
