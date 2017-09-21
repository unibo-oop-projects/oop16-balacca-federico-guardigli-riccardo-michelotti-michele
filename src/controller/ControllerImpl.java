package controller;


import java.io.IOException;
import java.util.List;
import model.Garment;
import model.Login;
import model.Shelf;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;
import view.shopcreator.UsrGListImpl;
import view.shopcreator.ShopCreatorController;
import model.ShopImpl;




public class ControllerImpl implements Controller{

	
		private SearchControllerImpl sci = SearchControllerImpl.getIstance();
		private ShopImpl shop = ShopImpl.getIstance();	
		private static ControllerImpl istance=null; 



	    private ControllerImpl() {}

	    
	    
	    public static ControllerImpl getIstance() {
	    	
	    		synchronized (ControllerImpl.class) {
	            
	    				if(istance==null){
	            	
	    						istance = new ControllerImpl();
	    				}
	    		}
	    		
	    		return istance;
	    }	  

	    
	    public List<Shelf> getShelfList(){
	    	
	    		return this.shop.getListofShelfs();
	    	
	    }
	    
	    
	    public void createNewShelf(int x, int y){
	    	
	    		this.shop.addNewShelf(x, y);
	    	
	    }
	    
	    
		@Override
		public List<Garment> getGarmentList() {
			
				return this.shop.getistofGarment();
			
		}
		
				
		@Override
		public void createNewGarment(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String uri, DressSize size) {
			
				GarmentManager.addGarmentToShop(name, price, brand, discount, shelfN, type, uri, size, this.shop);
				this.saveShop();
				ShopCreatorController shopCreator = ShopCreatorController.getIstance();
				UsrGListImpl flowPane = UsrGListImpl.getIstance();
				flowPane.garmentListView(shop.getistofGarment(), shopCreator.getFlp_list());
			
		}
		
		
		@Override
		public void deleteGarmentToShop(long code) {
			
				GarmentManager.DeleteGarment(code, this.shop);
				this.saveShop();
				ShopCreatorController shopCreator = ShopCreatorController.getIstance();
				UsrGListImpl flowPane = UsrGListImpl.getIstance();
				flowPane.garmentListView(shop.getistofGarment(), shopCreator.getFlp_list());
					
		}
		
		
		public void modifyGarmentToshop(String name, double price, Brand brand, boolean discount, int shelfN, TypeDress type,String uri, DressSize size, long code){
			
				shop.modifyGarment(GarmentManager.searchGarmentToShop(code, shop), name, price, brand, discount, shelfN, type, uri, size);
		}
				
	    
		@Override
		public List<Garment> multiSearch(TypeDress dress, Brand brand, DressSize size, boolean onSale, double priceMin, double priceMax ) {
		
				return sci.search(this.shop.getistofGarment(), dress, brand, size, onSale, priceMin, priceMax);
	
		}
	

		@Override
		public boolean loginMethod(String username, String password) {
		
				Login login = Login.getIstance();
		  	    return login.match(username, password);	
			
		}
	
	
		public void saveShop() {
		
				SerializerController.saveShop(shop);
		
		}
	   
	
		@Override
		public void loadShop() throws ClassNotFoundException, IOException {

			this.shop = SerializerController.loadShop(this.shop);
	
	    }

	
}
