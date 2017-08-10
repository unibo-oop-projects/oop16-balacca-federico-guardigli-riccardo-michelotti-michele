package model;

import java.io.Serializable;
import java.util.List;

public class ShelfImpl implements Shelf, Serializable{
	
	private int progressiveNum;
	private int[][] pos;
	private List<Garment> contents;
	
	public ShelfImpl(int n, int[][] p){
		this.progressiveNum=n;
		this.pos= p;
	}

	@Override
	public Integer getNShelf() {
		// TODO Auto-generated method stub
		return progressiveNum;
	}

	@Override
	public void setNShelf(int n) {
		// TODO Auto-generated method stub
		this.progressiveNum=n;
	}

	@Override
	public List<Garment> getContents() {
		// TODO Auto-generated method stub
		return this.contents;
	}

	@Override
	public void setContents(List<Garment> list) {
		// TODO Auto-generated method stub
		this.contents=list;
	}

	@Override
	public int[][] getPosShelf() {
		// TODO Auto-generated method stub
		return this.pos;
	}

	@Override
	public void setPosShelf(int[][] n) {
		// TODO Auto-generated method stub
		this.pos=n;
	}

}
