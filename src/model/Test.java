package model;

import static org.junit.Assert.*;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import controller.ControllerImpl;
import sun.security.jca.GetInstance;
import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class Test implements Serializable{
	
	private String fileName = "shop.ser";
			
		@org.junit.Test
	    public void testBasic() throws IOException, ClassNotFoundException {
	        // Creo le code Q1 e Q2, e metto un elemento in Q2 
	        Shop shop = ShopImpl.getIstance();
	        shop.addNewShelf(2, 2);
	        SerializationUtil.serialize(shop, fileName);
	        Shop shop2 = (Shop) SerializationUtil.deserialize(fileName);
	        assertEquals(shop2.getListofShelfs().size(),1);
	        // Verifico quali code sono vuote
	    }
		
}
