import java.util.Scanner;

public class Diesel implements Fuel {
	private int price;
	private String name;
	
	
	public Diesel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Diesel(int price, String name) {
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
		System.out.println("fuel is Diesel"+fuelName);
	}
	
	public void accept() {
		Scanner sc = new Scanner(System.in);

	
		System.out.println("Enter name");
		setName(sc.nextLine());
		System.out.println("Enter price");
		setPrice(sc.nextInt());
	}
	
	public void show() {
		System.out.println("Name"+getName());
		System.out.println("Price: "+getPrice());
		
	}
	
	@Override
	public String toString() {
		return "Petrol [price=" + price + ", name=" + name + "]";
	}
	
	

}