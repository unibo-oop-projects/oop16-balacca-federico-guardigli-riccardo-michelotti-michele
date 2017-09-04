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
import view.shopcreator.ShopCreatorController;

public class ShopImpl implements Shop, Serializable{
	
	private Map<ShelfImpl,int[][]> map; //numero scaffale e posizione
	private int[][] ShopMap ;
	private String shelfPath; // aggiungere path
	private List<ShelfImpl> list = new ArrayList<>();
	private List<Garment> GarmentList = new ArrayList<>();
	private static ShopImpl istance=null; //riferimento all' istanza

	
	private ShopImpl() {
	
	}
	

    public static ShopImpl getIstance() {
        synchronized (ShopImpl.class) {
            if(istance==null){
                    istance = new ShopImpl();
            }
        }
        return istance;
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
	
	public void addToGarmentList(Garment g) {
		this.GarmentList.add(g);
	}
	
	
	public void DelToGarmentList(int num){
		
		this.GarmentList.remove(num);
	}
	
	
	public List<Garment> getGarmentList(){
		return this.GarmentList;
	}
	
	
	
	@Override
	public void createDirectory(String directory) {
		// TODO Auto-generated method stub
		File dir = new File(directory);
		dir.mkdir();
	}
	
}
