package model;

public class main2 {
	
	public Dress dress = new DressImpl("Zoom", 100.00 , "Nike", 0, 'M');
	
	public void Print(){
		System.out.println(dress.getSize());
	}
	
}
