package model;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShelfImpl implements Shelf, Serializable{
	
	private int progressiveNum;
	private int posX;
	private int posY;
	private String shelfPath;
	private List<ShelfImpl> serializeShelfList = new ArrayList<>();
	private List<ShelfImpl> deserializedShelfList = new ArrayList<>();
	
	public ShelfImpl(int n, int pX, int pY){
		this.progressiveNum=n;
		this.posX= pX;
		this.posY= pY;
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
	public int getPosXShelf() {
		// TODO Auto-generated method stub
		return this.posX;
	}

	@Override
	public int getPosYShelf() {
		// TODO Auto-generated method stub
		return this.posY;
	}
	
	@Override
	public void setPosShelf(int nX, int nY) {
		// TODO Auto-generated method stub
		this.posX=nX;
		this.posY=nY;
	}
	
	public void addShelf(int posX, int posY) {
		ShelfImpl s = new ShelfImpl(progressiveNum++, posX, posY);
		serializeShelfList.add(s);
	}
	
	public void removeShelf(int n) {
		serializeShelfList.remove(n);
	}
	
	// scrive su file .ser la lista degli scaffali
	public void serializeListShelf() {
		// TODO Auto-generated method stub
		try {
			SerializationUtil.serialize(serializeShelfList,shelfPath) ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	// legge file .ser contenente la lista degli scaffali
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
	
	@Override
	public void setPath() {
		// TODO Auto-generated method stub
		this.shelfPath=System.getProperty("user.home")+"/ShopAssistant";
	}

}
