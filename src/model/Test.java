package model;

import static org.junit.Assert.*;

import java.io.IOException;
import java.io.Serializable;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class Test implements Serializable{
	
	private String fileName1 = "shop.ser";
	private String fileName2 = "shop2.ser";

			
		@org.junit.Test
	    public void testBasicShelfs() throws IOException, ClassNotFoundException {
	        Shop shop = ShopImpl.getIstance();
	        shop.addNewShelf(2, 2);
	        SerializationUtil.serialize(shop, fileName1);
	        Shop shop2 = (Shop) SerializationUtil.deserialize(fileName1);
	        assertEquals(shop2.getListofShelfs().get(0).getPosXShelf(),2);
	        assertEquals(shop2.getListofShelfs().get(0).getPosYShelf(),2);
	    }
		
		@org.junit.Test
	    public void testBasicGarment() throws IOException, ClassNotFoundException {
	        Shop shop = ShopImpl.getIstance();
	        shop.insertNewGarment("Air Max", 200.00, Brand.NIKE, false, 1, TypeDress.SHOES, null, DressSize.L, 1111);
	        SerializationUtil.serialize(shop, fileName2);
	        Shop shop2 = (Shop) SerializationUtil.deserialize(fileName2);
	        assertEquals(shop2.getListofGarment().get(0).getCodeNum(),1111);
	        assertEquals(shop2.getListofGarment().get(0).getBrand(),Brand.NIKE);
	    }
		
		
}
