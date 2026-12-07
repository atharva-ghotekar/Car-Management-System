package shri.com.HomeWork;

import java.util.Scanner;

public class petrol implements Fuel{
	private int price;
	private String name;
	
	
	public petrol() {
		super();
		// TODO Auto-generated constructor stub
	}
	public petrol(int price, String name) {
		super();
		this.price = price;
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public void fuelName(String fuelName) {
		System.out.println("fuel is petrol"+fuelName);
	}
	
	public void acept() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter name");
		setName(sc.nextLine());
		System.out.println("Enter price");
		setPrice(sc.nextInt());
		    sc.nextLine();

	}
	
	public void show() {
		System.out.println("Name:"+getName());
		System.out.println("Petrol Price: "+getPrice());
		
	}
	
	@Override
	public String toString() {
		return "petrol [price=" + price + ", name=" + name + "]";
	}
	
	
	
	
}
