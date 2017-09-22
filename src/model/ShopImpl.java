package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class ShopImpl implements Shop, Serializable{
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Shelf> list = new ArrayList<>();
	private List<Garment> garmentList = new ArrayList<>();
	private static ShopImpl istance=null; //riferimento all' istanza
	private IdCodeCounterImpl dressCode;
	private ShelfCodeCounterImpl shelfCode;

	
	private ShopImpl() {
		dressCode=new IdCodeCounterImpl();
		this.shelfCode=new ShelfCodeCounterImpl();
	}
	

    public static ShopImpl getIstance() {
        synchronized (ShopImpl.class) {
            if(istance==null){
                    istance = new ShopImpl();
            }
        }
        return istance;
    }
	
    public void insertNewGarment(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type, String URI, DressSize size, long codeNum) {
    		Garment g = new GarmentImpl(name, price, brand, discount, shelfN, type, URI, size, codeNum);
    		this.garmentList.add(g);
    }
    
    public void deleteGarment(final int num) {
    		garmentList.remove(num);
    }
    
    public void modifyGarment(String name, double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size, long code) {
    		for(Garment elem : this.garmentList){
    			if(elem.getCodeNum() == code){
    				elem.setName(name);
    				elem.setPrice(price);
    				elem.setBrand(brand);
    				elem.setDiscount(discount);
    				elem.setShelfNum(shelfN);
    				elem.setType(type);
    				elem.setPhoto(URI);
    				elem.setSize(size);
    			}
    			
    		}
    }
    
    public List<Garment> getistofGarment(){
    		return this.garmentList;
    }
    
    public void addNewShelf(int pX, int pY) {
    		
    		Shelf s = new ShelfImpl(this.shelfCode.getCode(), pX, pY);
    		this.list.add(s);
    }
    
    public void deleteShelf(final int x, final int y) {
    		
    	
    	
    	for (Iterator<Shelf> iterator = this.list.iterator(); iterator.hasNext(); ) {
		    
			Shelf shelf = iterator.next();
			
			if (shelf.getPosXShelf() == x && shelf.getPosYShelf() == y) {
       
					iterator.remove();
    
			}			
    	}
    		
    }
    
    public void modifyShelf(final int num, int nX, int nY, int n) {
    		this.list.get(num).setPosShelf(nX, nY);
    		this.list.get(num).setNShelf(n);
    }
   
	public List<Shelf> getListofShelfs() { //La lista degli scaffali equivale automaticamente alla mappa del negozio
		// TODO Auto-generated method stub
		return this.list;
	}
	
	public void setListofGarment(List<Garment> list) {
		this.garmentList=list;
	}
	
	public void setListofShelfs(List<Shelf> list) {
		this.list=list;
	}
	
	public int getPositionX(ShelfImpl s){
		return s.getPosXShelf();
	}
	public int getPositionY(ShelfImpl s){
		return s.getPosYShelf();
	}
	
	public IdCodeCounterImpl getCodeCounter() {
		return this.dressCode;
	}
	
	public ShelfCodeCounterImpl getShelfCodeCounter() {
		return this.shelfCode;
	}
	
}
