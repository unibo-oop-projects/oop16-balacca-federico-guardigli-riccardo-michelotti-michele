package model;

public interface Garment {
	
	public String getName();
	public Double getPrice();
	public String getBrand();
	public Integer getDiscount(); //getSconto
	public void setDiscount(Integer n);
	public void setPrice(Double fPrice);
	public void setShelfNum(Integer nShelf);
	public Integer getShelfNum();

}
