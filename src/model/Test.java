package model;

import java.io.IOException;
import java.io.Serializable;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class Test implements Serializable{
	
	/*public static void main(String[] args){
		String fileName="Garment.ser";
		String fileNameShelf="Shelf.ser";
		Garment dress = new GarmentImpl("Air Max", 100.00, Brand.NIKE, false, 1, TypeDress.SHOES, null, DressSize.M);
		Garment dress2 = new GarmentImpl("Free Run", 200.00, Brand.NIKE, false, 1, TypeDress.SHOES, null, DressSize.M);

		Shelf shelf = new ShelfImpl(1, 2, 2);
		
		//serialize to file
		try {
			SerializationUtil.serialize(dress, fileName);
			SerializationUtil.serialize(shelf, fileNameShelf);
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
		GarmentImpl dressNew = null;
		ShelfImpl shelfNew = null;
		try {
			dressNew = (GarmentImpl) SerializationUtil.deserialize(fileName);
			shelfNew = (ShelfImpl) SerializationUtil.deserialize(fileNameShelf);
		} catch (ClassNotFoundException | IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("dress Object::"+dress.getName());
		System.out.println("dressNew Object::"+dressNew.getName());
		
		System.out.println("shelf Object::"+shelf.getNShelf());
		System.out.println("shelfNew Object::"+shelfNew.getNShelf());
	}*/
}
