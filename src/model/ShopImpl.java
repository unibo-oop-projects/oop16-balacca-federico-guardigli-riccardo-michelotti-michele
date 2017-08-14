package model;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import utilities.TypeDress;

public class ShopImpl implements Shop, Serializable{
	
	private Map<ShelfImpl,int[][]> map; //numero scaffale e posizione
	private int[][] dim;
	private String shelfPath; // aggiungere path
	List<ShelfImpl> list = new ArrayList<>();
	
	public ShopImpl(int [][] dim) {
		this.dim=dim;
	}
	

	@Override
	public List<ShelfImpl> getListofShelfs() {
		// TODO Auto-generated method stub
		try {
			list.addAll((Collection<? extends ShelfImpl>) SerializationUtil.deserialize(shelfPath));
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return this.list;
	}
	
	public int[][] getPosition(ShelfImpl s){
		return s.getPosShelf();
	}
	
}
