package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShopImpl implements Shop, Serializable{
	
	private Map<ShelfImpl,int[][]> map; //numero scaffale e posizione
	private int[][] dim;
	
	public ShopImpl(int [][] dim) {
		this.dim=dim;
	}
	

	@Override
	public void addShelf(ShelfImpl s, int[][] pos) {
		// TODO Auto-generated method stub
		map.put(s, pos);
	}

	@Override
	public List<ShelfImpl> getListofShelfs() {
		// TODO Auto-generated method stub
		List<ShelfImpl> list = new ArrayList();
		list.addAll(map.keySet());
		return list;
	}
	
	public int[][] getPosition(ShelfImpl s){
		return map.get(s);
	}


	@Override
	public void removeShelf(ShelfImpl s) {
		// TODO Auto-generated method stub
		map.remove(s);
	}

}
