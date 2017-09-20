package model;

import java.io.Serializable;

public class ShelfCodeCounterImpl implements ShelfCodeCounter, Serializable{

	private int codeNum;
	
    public ShelfCodeCounterImpl() {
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
