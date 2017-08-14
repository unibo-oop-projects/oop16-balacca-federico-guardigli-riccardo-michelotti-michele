package model;

import java.io.IOException;
import java.io.Serializable;

public class Test implements Serializable{
	
	/*public static void main(String[] args){
		String fileName="employee.ser";
		DressImpl dress = new DressImpl("T-Shirt", 50.00 , "Nike", 0, 'S');
		
		//serialize to file
		try {
			SerializationUtil.serialize(dress, fileName);
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
		DressImpl dressNew = null;
		try {
			dressNew = (DressImpl) SerializationUtil.deserialize(fileName);
		} catch (ClassNotFoundException | IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("dress Object::"+dress);
		System.out.println("dressNew Object::"+dressNew);
	}*/
}
