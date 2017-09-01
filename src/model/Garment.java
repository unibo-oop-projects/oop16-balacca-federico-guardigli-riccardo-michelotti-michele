package model;

import java.util.List;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Garment {
	
	public String getName();
	public Double getPrice();
	public Brand getBrand();
	public Boolean getDiscount(); //getSconto
	public void setDiscount(Boolean b);
	public void setPrice(Double fPrice);
	public void setShelfNum(Integer nShelf);
	public Integer getShelfNum();
	public TypeDress getTypeDress();
	public void setPhoto(String path);
	public String getPhoto();
	//public void newGarment(String name, Double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size);
	//public void serializeListGarment();
	//public List<GarmentImpl> deserializeListGarment();
	public void setPath();
	public DressSize getSize();
	public void setName(String name);
	public void setBrand(Brand brand);
	public void setSize(DressSize size);
	public void setType(TypeDress dress);

}
