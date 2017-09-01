package model;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import utilities.Brand;
import utilities.DressSize;
import utilities.TypeDress;

public class GarmentImpl implements Garment, Serializable{
	
	private String name;
	private Double price;
	private Brand brand;
	private boolean discount;
	private Integer shelfN;
	private TypeDress type;
	private 	DressSize size;
	private String URI;
	private String garmentPath;
	private long codeNum;
	//private List<GarmentImpl> garmentList = new ArrayList();
	//private List<GarmentImpl> deserializedList = new ArrayList<>();
	
	public GarmentImpl(String name, Double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size, long codeNum) {
		// TODO Auto-generated constructor stub
		super();
		this.name=name;
		this.price=price;
		this.brand=brand;
		this.discount=discount;
		this.shelfN=shelfN;
		this.type=type;
		this.URI=URI;
		this.size=size;
		this.codeNum = codeNum;
	}
	
	public DressSize getSize() {
		// TODO Auto-generated method stub
		return size;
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
	public Brand getBrand() {
		// TODO Auto-generated method stub
		return brand;
	}

	@Override
	public Boolean getDiscount() {
		// TODO Auto-generated method stub
		return discount;
	}

	
	
	public void setName(String name){
		
		this.name = name;
	}
	
	public void setBrand(Brand brand){
		this.brand = brand;
	}
	
	public void setType(TypeDress dress){
		this.type = dress;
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
	
	public void setSize(DressSize size){
		this.size = size;
	}

	@Override
	public void setShelfNum(Integer nShelf) {
		// TODO Auto-generated method stub
		this.shelfN=nShelf;
	}

	@Override
	public void setPhoto(String path) {
		// TODO Auto-generated method stub
		this.URI=path;
	}
	
	@Override
	public void setPath() {
		// TODO Auto-generated method stub
		this.garmentPath=System.getProperty("user.home")+"/ShopAssistant";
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
	public String getPhoto() {
		// TODO Auto-generated method stub
		return this.URI;
	}
	
	/*public void newGarment(String name, Double price, Brand brand, boolean discount, Integer shelfN, TypeDress type, String URI, DressSize size) {
		GarmentImpl garment = new GarmentImpl(name, price, brand, discount, shelfN, type, URI, size);
		garmentList.add(garment);
	}

	@Override
	public void serializeListGarment() {
		// TODO Auto-generated method stub
		try {
			SerializationUtil.serialize(garmentList,garmentPath) ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public List<GarmentImpl> deserializeListGarment() {
		// TODO Auto-generated method stub
		try {
			deserializedList.addAll((Collection<? extends GarmentImpl>) SerializationUtil.deserialize(garmentPath));
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return this.deserializeListGarment();
	}

	*/

}
