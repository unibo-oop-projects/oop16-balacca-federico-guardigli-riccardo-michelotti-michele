package model;

import utilities.TypeDress;

public class GarmentImpl implements Garment{
	
	private String name;
	private Double price;
	private String brand;
	private boolean discount;
	private Integer shelfN;
	private TypeDress type;
	private String URI;
	
	public GarmentImpl(String name, Double price, String brand, boolean discount, Integer shelfN, TypeDress type, String URI) {
		// TODO Auto-generated constructor stub
		super();
		this.name=name;
		this.price=price;
		this.brand=brand;
		this.discount=discount;
		this.shelfN=shelfN;
		this.type=type;
		this.URI=URI;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}

	@Override
	public Double getPrice() {
		// TODO Auto-generated method stub
		return price;
	}

	@Override
	public String getBrand() {
		// TODO Auto-generated method stub
		return brand;
	}

	@Override
	public Boolean getDiscount() {
		// TODO Auto-generated method stub
		return discount;
	}

	@Override
	public void setDiscount(Boolean b) {
		// TODO Auto-generated method stub
		this.discount=b;
	}

	@Override
	public void setPrice(Double fPrice) {
		// TODO Auto-generated method stub
		this.price=fPrice;
	}

	@Override
	public void setShelfNum(Integer nShelf) {
		// TODO Auto-generated method stub
		this.shelfN=nShelf;
	}

	@Override
	public Integer getShelfNum() {
		// TODO Auto-generated method stub
		return this.shelfN;
	}

	@Override
	public TypeDress getTypeDress() {
		// TODO Auto-generated method stub
		return this.type;
	}

	@Override
	public void setPhoto(String path) {
		// TODO Auto-generated method stub
		this.URI=path;
	}

	@Override
	public String getPhoto() {
		// TODO Auto-generated method stub
		return this.URI;
	}

}
