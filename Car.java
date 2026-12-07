
package shri.com.HomeWork;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Scanner;


public class Car extends Vehical implements Comparable<Car>,Comparator<Car> {
	


    private int carno, manufacturedate;

    private Fuel fuel;


    private static ArrayList<Car> c = new ArrayList<>();
    
    

    public Car() {
        super();
    }

    public Car(String name, String model, int price) {
        super(name, model, price);
        c.add(this);
        
    }

   

    public int getCarno() {
        return carno;
    }

    public void setCarno(int carno) {
        this.carno = carno;
    }

    public int getManufacturedate() {
        return manufacturedate;
    }

    public void setManufacturedate(int manufacturedate) {
        this.manufacturedate = manufacturedate;
    }

    public Fuel getFuel() {
        return fuel;
    }

    public void setFuel(Fuel fuel) {
        this.fuel = fuel;
    }
    
    public static void sortCarPrice() {
//		Collections.sort(c);
    	Collections.sort(c,new Car());
	}
	
	
@Override
public int compareTo(Car o) {
	// TODO Auto-generated method stub
	if(super.getPrice()>o.getPrice()) {
		return 1;
	}else if(super.getPrice()<o.getPrice()) {
		return -1;
	}
	else {
		return 0;
	}
}

    

    @Override
public String toString() {
	return "Car [carno=" + carno + ", manufacturedate=" + manufacturedate + ", fuel=" + fuel + "]";
}

	@Override
    public void accept() {
    	Scanner sc = new Scanner(System.in);


        System.out.println("Enter Car Name:");
        setName(sc.nextLine());

        System.out.println("Enter Car Model:");
        setModel(sc.nextLine());

        System.out.println("Enter Car Price:");
        setPrice(sc.nextInt());

        System.out.println("Enter Car No:");
        setCarno(sc.nextInt());

        System.out.println("Enter Car Manufacture Date:");
        setManufacturedate(sc.nextInt());

        sc.nextLine();

        System.out.println("\nSelect Fuel:");
        System.out.println("1. Petrol");
        System.out.println("2. Diesel");
        System.out.println("3. CNG");
        

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                fuel = new petrol();
                break;

            case 2:
                fuel = new Disel();
                break;

            case 3:
                fuel = new Cng();
                break;

            default:
                System.out.println("Invalid Fuel Choice");
                fuel = null;
                return;
        }

        fuel.fuelName(getName());
    }
   
  @Override
    public void show() {

        System.out.println("Car Name: " + getName());
        System.out.println("Car Model: " + getModel());
        System.out.println("Car Price: " + getPrice());
        System.out.println("Car No: " + getCarno());
        System.out.println("Car Manufacture Date: " + getManufacturedate());

        System.out.println("Fuel Details:");
        System.out.println("Fuel Details:");

        if (fuel != null) {
            fuel.show();
        }
  
  }

    

    public static void addPro() {
    	Scanner sc = new Scanner(System.in);


        Car car = new Car();

        car.accept();

        if (car.fuel != null) {

            c.add(car);

            System.out.println("Car Added Successfully");
        }

        else {
            System.out.println("Car Not Added");
        }
    }

   

    public static void searchD() {
    	Scanner sc = new Scanner(System.in);


        System.out.println("Enter Car Name:");
        String n = sc.nextLine();
        Iterator<Car> itr= c.iterator();
        while(itr.hasNext()) {
        	Car car= itr.next();
        	if(n.equalsIgnoreCase(car.getName())) {
        		System.out.println("Car Found....");
        	car.show();
        	return;
        	}
        }
        System.out.println("Car Not Found");
    }



    public static void deleteD() {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter name: ");
    	String n= sc.nextLine();
    	Iterator<Car> itr= c.iterator();
    	while(itr.hasNext()) {
    		Car car= itr.next();
    		if(n.equalsIgnoreCase(car.getName())) {
    			itr.remove();
    			return;

    		}
    	}
    	System.out.println("not deleted");
    
    }

   
    

    public static void updateD() {
    	Scanner sc = new Scanner(System.in);


        System.out.println("Enter Car Name:");
        String n = sc.nextLine();

        for (int i = 0; i < c.size(); i++) {

            if (n.equalsIgnoreCase(c.get(i).getName())) {

                System.out.println("Enter Updated Details:");

                Car car = new Car();

                car.accept();

                if (car.fuel != null) {

                    c.set(i, car);

                    System.out.println("Car Updated Successfully");
                }

                else {
                    System.out.println("Invalid Fuel Choice. Old Details Retained");
                }

                return;
            }
        }

        System.out.println("Car Not Found");
    }



    public static void showData() {
    	  Scanner sc = new Scanner(System.in);
    	System.out.println("Enter name: ");
    	String n= sc.nextLine();
    	for(Car c: c) {
    		if(n.equalsIgnoreCase(c.getName())) {
    			c.show();
    			return;
    		}
    		
    	}
    	System.out.println("car no found");
    }
 


      public static void optionsCURD() {

    Scanner sc = new Scanner(System.in);

    while (true) {

        System.out.println("\n===== CAR MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Car");
        System.out.println("2. Search Car");
        System.out.println("3. Delete Car");
        System.out.println("4. Update Car");
        System.out.println("5. Show");
        System.out.println("6. Exit");
        System.out.println("7. Sort Car By Price");

        System.out.println("Enter Your Choice:");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                addPro();
                break;

            case 2:
                searchD();
                break;

            case 3:
                deleteD();
                break;

            case 4:
                updateD();
                break;
                
            case 5:
            	showData();
                break;

            case 6:
                System.out.println("Thank You!");
                return;
                
            case 7:
            	sortCarPrice();
                System.out.println("Cars Sorted Successfully");
                for(Car car : c) {
                    car.show();
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}

	  @Override
	  public int compare(Car o1, Car o2) {
		
		  if(o1.getPrice()>o2.getPrice()) {
				return 1;
			}else if(o1.getPrice()<o2.getPrice()) {
				return -1;
			}
			else {
				return 0;
			}
	  }
}
