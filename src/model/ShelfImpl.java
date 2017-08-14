package model;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ShelfImpl implements Shelf, Serializable{
	
	private int progressiveNum;
	private int[][] pos;
	private List<GarmentImpl> contents;
	private String shelfPath;
	private List<ShelfImpl> shelfList = new ArrayList<>();
	private List<ShelfImpl> deserializedShelfList = new ArrayList<>();
	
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
	public List<GarmentImpl> getContents() {
		// TODO Auto-generated method stub
		return this.contents;
	}

	@Override
	public void setContents(List<GarmentImpl> list) {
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
	
	public void addShelf(int[][] pos) {
		ShelfImpl s = new ShelfImpl(progressiveNum++, pos);
		shelfList.add(s);
	}
	
	public void removeShelf(int n) {
		shelfList.remove(n);
	}
	
	public void serializeListShelf() {
		// TODO Auto-generated method stub
		try {
			SerializationUtil.serialize(shelfList,shelfPath) ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public List<ShelfImpl> deserializeListShelf() {
		// TODO Auto-generated method stub
		try {
			deserializedShelfList.addAll((Collection<? extends ShelfImpl>) SerializationUtil.deserialize(shelfPath));
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return this.deserializedShelfList;
	}

}
