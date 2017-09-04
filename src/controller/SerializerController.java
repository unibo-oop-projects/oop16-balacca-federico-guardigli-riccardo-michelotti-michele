package controller;

import java.io.File;

import java.io.IOException;

import model.SerializationUtil;
import model.ShopImpl;

public class SerializerController {
	
	private static final  String SHOP_FILE_NAME = "fileshop.ser";
	private static final String DIRECTORY = System.getProperties().getProperty("user.home") + "\\ShopAssistant";
	
	
	
	public static void stampa(){
		
		System.out.println(DIRECTORY);
		
	}
	
	
	
	public static void inizializedDirectory(ShopImpl shop){
		
		shop.createDirectory(DIRECTORY);
		
		
	}
	
	
	public String getDirectory(){
		
		return DIRECTORY;
		
	}
	
public static ShopImpl loadShop(ShopImpl shop) {
	
	   if(new File(DIRECTORY + "\\" + SHOP_FILE_NAME).exists()){
		   
	   
		   try {
			   shop = (ShopImpl)SerializationUtil.deserialize(DIRECTORY + "\\" + SHOP_FILE_NAME);
		   } catch (ClassNotFoundException e) {
			   e.printStackTrace();
		   } catch (IOException e) {
			e.printStackTrace();
		   }
	   } else {
		   
		   inizializedDirectory(shop);
		   saveShop(shop);
	   }
	   
	   return shop;
	
}


	public static void saveShop(ShopImpl shop) {
		
		try {
			SerializationUtil.serialize(shop, DIRECTORY + "\\" + SHOP_FILE_NAME);		
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
    
	



	
	
	

}
