package model;

import java.util.List;

import utilities.TypeDress;

public interface Garment {
	
	public String getName();
	public Double getPrice();
	public String getBrand();
	public Boolean getDiscount(); //getSconto
	public void setDiscount(Boolean b);
	public void setPrice(Double fPrice);
	public void setShelfNum(Integer nShelf);
	public Integer getShelfNum();
	public TypeDress getTypeDress();
	public void setPhoto(String path);
	public String getPhoto();
	public void newGarment(String name, Double price, String brand, boolean discount, Integer shelfN, TypeDress type, String URI);
	public void serializeListGarment();
	public List<GarmentImpl> deserializeListGarment();

}
