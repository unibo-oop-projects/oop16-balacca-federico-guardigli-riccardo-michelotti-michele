package model;

public class GarmentImpl implements Garment{
	
	private String name;
	private Double price;
	private String brand;
	private Integer discount;
	
	public GarmentImpl(String name, Double price, String brand, Integer discount) {
		// TODO Auto-generated constructor stub
		this.name=name;
		this.price=price;
		this.brand=brand;
		this.discount=discount;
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
	public Integer getDiscount() {
		// TODO Auto-generated method stub
		return discount;
	}

	@Override
	public void setDiscount(Integer n) {
		// TODO Auto-generated method stub
		this.discount=n;
	}

	@Override
	public void setPrice(Double fPrice) {
		// TODO Auto-generated method stub
		this.price=fPrice;
	}

}
