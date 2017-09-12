package model;

import java.io.File;
import java.nio.file.*;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import javafx.scene.layout.Pane;
import utilities.TypeDress;

public class ShopImpl implements Shop, Serializable{
	
	private Map<ShelfImpl,int[][]> map; //numero scaffale e posizione bidimensionale
	private Pane[][] dim;
	private String shelfPath;
	private List<ShelfImpl> list = new ArrayList<>(); //lista scaffali
	private List<Garment> itemViewList = new ArrayList<>(); //lista vestiti
	
	public ShopImpl(Pane [][] dim) {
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
	
	public int getPositionX(ShelfImpl s){
		return s.getPosXShelf();
	}
	public int getPositionY(ShelfImpl s){
		return s.getPosYShelf();
	}
	
	public void setSellList(Garment g) {
		this.itemViewList.add(g);
	}
	
	
	public void DelToSellList(int num){
		
		this.itemViewList.remove(num);
	}
	
	
	public List<Garment> getSellList(){
		return this.itemViewList;
	}
	
	
	
	@Override //crea la directory per salvare i file .ser
	public void createDirectory() {
		// TODO Auto-generated method stub
		File dir = new File("user.home/ShopAssistant");
		dir.mkdir();
	}
	
}
