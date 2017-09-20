package model;

import java.util.List;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public interface Garment {
	
	String getName();
	double getPrice();
	Brand getBrand();
	Boolean getDiscount(); //getSconto
	int getShelfNum();
	TypeDress getTypeDress();
	String getPhoto();
	DressSize getSize();
	long getCodeNum();
	
	void setDiscount(Boolean b);
	void setPrice(Double fPrice);
	void setShelfNum(Integer nShelf);
	void setPhoto(String path);
	
	void setName(String name);
	void setBrand(Brand brand);
	void setSize(DressSize size);
	void setType(TypeDress dress);

}
