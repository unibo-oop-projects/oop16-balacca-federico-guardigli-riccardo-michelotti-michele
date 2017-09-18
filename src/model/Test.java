package model;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import controller.ControllerImpl;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class Test implements Serializable{
	
	public static void main(String[] args) throws ClassNotFoundException, IOException{
		
		ControllerImpl controller = new ControllerImpl();
		
		Shop shop = controller.loadShop();
		
		shop.addNewShelf(4, 5, 7);
		
		shop.addNewShelf(7, 3, 2);
		
		controller.saveShelf();
		
		shop.insertNewGarment("ciao", 100, Brand.ANY, false, 1, TypeDress.SHOES, null, DressSize.M, 11119);
		
		controller.saveGarment();
		
		List<Garment> list = controller.loadGarments();
		List<Shelf> list2 = controller.loadShelf();
		
		list.forEach(e->{
			System.out.println(e.getName()+" "+e.getCodeNum());
		});
		
		list2.forEach(i->{
			System.out.println(i.getNShelf()+" "+i.getPosXShelf()+i.getPosYShelf());
		});

		/*String fileName="Garment.ser";
		String fileNameShelf="Shelf.ser";

		Shelf shelf = new ShelfImpl(1, 2, 2);
		Shop shop  = new ShopImpl();
		
		shop.insertNewGarment("Air Max", 200, Brand.NIKE, false, 2, TypeDress.SHOES, null, DressSize.M, 11112);
		shop.insertNewGarment("Tubular", 100, Brand.ADIDAS, false, 1, TypeDress.SHOES, null, DressSize.L, 11113);
		
		List<Garment> garmentList = shop.getistofGarment();
		
		List<Garment> arrayList = new ArrayList<>();
		
		//serialize to file
		try {
			SerializationUtil.serialize(garmentList, fileName);
			
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
        try
        {
            arrayList = (List) SerializationUtil.deserialize(fileName);

         }catch(IOException ioe){
             ioe.printStackTrace();
             return;
          }catch(ClassNotFoundException c){
             System.out.println("Class not found");
             c.printStackTrace();
             return;
          }
        arrayList.forEach(e->{
        	System.out.println(e.getCodeNum());
        });
		*/
	}
}
