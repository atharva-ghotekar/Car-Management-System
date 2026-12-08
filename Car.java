
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Scanner;

public class Car extends Vehical implements Comparable<Car>, Comparator<Car> {

	private int carno, manufacturedate;

	private Fuel fuel;

	private static ArrayList<Car> c = new ArrayList<>();
	public static ArrayList<Car> getCars() {
	    return c;
	}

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
			fuel = new Petrol();
			break;

		case 2:
			fuel = new Diesel();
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
		fuel.accept();
	}

	@Override
	public void show() {
		System.out.println("------------------------------------");
		System.out.println("Car Name: " + getName());
		System.out.println("Car Model: " + getModel());
		System.out.println("Car Price: " + getPrice());
		System.out.println("Car No: " + getCarno());
		System.out.println("Car Manufacture Date: " + getManufacturedate());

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
		Iterator<Car> itr = c.iterator();
		while (itr.hasNext()) {
			Car car = itr.next();
			if (n.equalsIgnoreCase(car.getName())) {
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
		String n = sc.nextLine();
		Iterator<Car> itr = c.iterator();
		while (itr.hasNext()) {
			Car car = itr.next();
			if (n.equalsIgnoreCase(car.getName())) {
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
		String n = sc.nextLine();
		for (Car c : c) {
			if (n.equalsIgnoreCase(c.getName())) {
				c.show();
				return;
			}

		}
		System.out.println("car no found");
	}
	
	
	// descending order

		@Override
		public int compare(Car o1, Car o2) {
			return Integer.compare(o1.getPrice(), o2.getPrice());
		}

		public static void sortDesending() {
			Collections.sort(c, Collections.reverseOrder());
		}

		// Ascending order

		@Override
		public int compareTo(Car o) {
			return Integer.compare(getPrice(), o.getPrice());
		}

		public static void sortAscending() {
			Collections.sort(c);

		}
	//Max price
		public static void Max() {
				if (c.isEmpty()) {
					System.out.println("No Cars Available");
					return;
				}
			Iterator<Car> itr = c.iterator();
			Car max = itr.next();
			while (itr.hasNext()) {
				Car car = itr.next();
				if (car.getPrice() > max.getPrice()) {
					max = car;
				}

			}
			System.out.println("-------------------------");
			System.out.println("Max Price: " + max);
			max.show();
		}
		
		//Min Price

		public static void MinCar() {
				if (c.isEmpty()) {
					System.out.println("No Cars Available");
					return;
				}
			Iterator<Car> itr = c.iterator();
			Car min = itr.next();
			while (itr.hasNext()) {
				Car car = itr.next();
				if (car.getPrice() < min.getPrice()) {
					min = car;
				}

			}
			System.out.println("---------------------------------");
			System.out.println("Minumun Price Car: " + min);
			min.show();
		}
	//Total Of Cars price
		public static void total() {
			Iterator<Car> itr = c.iterator();
			int count = 0, sum = 0;
			while (itr.hasNext()) {
				Car car = itr.next();
				count++;
				sum = sum + car.getPrice();

			}
			System.out.println("-------------------------");
			System.out.println("total cars: " + count);
			System.out.println("sum of all cars: " + sum);
		}
		
		//Avg of alll cars

		public static void average() {
				if (c.isEmpty()) {
					System.out.println("Avrage price of Cars: 0.0");
					return;
				}
			Iterator<Car> itr = c.iterator();
			double count = 0, sum = 0, avg;

			while (itr.hasNext()) {
				Car car = itr.next();
				count++;
				sum = sum + car.getPrice();
			}
			avg = sum / count;
			System.out.println("-----------------------------");
			System.out.println("Avrage price of Cars: " + avg);

		}

		// show only have Petrol fuel
		public static void onlyPetrol() {
			Iterator<Car> itr = c.iterator();
			boolean found = false;
			while (itr.hasNext()) {
				Car car = itr.next();
				if (car.getFuel() instanceof Petrol) {
					System.out.println("-------------Petrol----------------");
					car.show();
					found = true;
				}
			}
			if (found == false) {
				System.out.println("Petrol Fule  Not Founded...");
			}
		}

		public static void onlyDiesel() {
			Iterator<Car> itr = c.iterator();
			boolean found = false;
			while (itr.hasNext()) {
				Car car = itr.next();
				if (car.getFuel() instanceof Diesel) {
					car.show();
					found = true;
				}
			}
			if (found == false) {
				System.out.println("Diesel Fuel Not Founded");
			}
		}

		public static void onlyCng() {
			Iterator<Car> itr = c.iterator();
			boolean found = false;
			while (itr.hasNext()) {
				Car car = itr.next();
				if (car.getFuel() instanceof Cng) {
					System.out.println("-----------------------------");
					car.show();
					found = true;
				}
			}
			if (found == false) {
				System.out.println("Diesel Fuel Not Founded");
			}
		}

	public static void optionsWithoutStram() {

		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("\n===== CAR MANAGEMENT SYSTEM =====");
			System.out.println("1. Add Car");
			System.out.println("2. Search Car");
			System.out.println("3. Delete Car");
			System.out.println("4. Update Car");
			System.out.println("5. Show");
			System.out.println("6. Sort Car By Asc Price");
			System.out.println("7. Sort Car By DscPrice");
			System.out.println("8. For max car price");
			System.out.println("9. For min car price");
			System.out.println("10. All Cars Price");
			System.out.println("11. Avg All Cars Price");
			System.out.println("12. Find only Petrol Fuel Car");
			System.out.println("13. Find only Diesel Fuel Car");
			System.out.println("14. Find only CNG Fuel Car");
			System.out.println("15. Exit");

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
				sortAscending();
				System.out.println("Cars Low To High Sorted Successfully");
				for (Car car : c) {
					car.show();
				}
				break;

			case 7:
				sortDesending();
				System.out.println("Cars  Higher To Lower Sorted Successfully");
				for (Car car : c) {
					car.show();
				}
				break;
				
			case 8:
				Max();
				break;

			case 9:
				MinCar();
				break;

			case 10:
				total();
				break;

			case 11:
				average();
				break;

			case 12:
				onlyPetrol();
				break;
				
			case 13:
				onlyDiesel();
				break;
				
			case 14:
				onlyCng();
				break;
				
			case 15:
				System.out.println("Thank You........");
				return;
				

			default:
				System.out.println("Invalid Choice");
			}
		}
	}
	
	
    // WITH STREAM API
	
	// Print All Cars

    public static void streamShowAll() {

        c.stream()
         .forEach(car -> car.show());
    }

    //  Total Price

    public static void streamTotal() {

        int sum = c.stream()
                   .mapToInt(car -> car.getPrice())
                   .sum();

        System.out.println("Total Price: " + sum);
    }

    //  Average Price

    public static void streamAverage() {

        double avg = c.stream()
                      .mapToInt(car -> car.getPrice())
                      .average()
                      .orElse(0.0);

        System.out.println("Average Price: " + avg);
    }

    // Count Cars

    public static void streamCount() {

        long count = c.stream().count();

        System.out.println("Total Cars: " + count);
    }

    //  Maximum Price Car

    public static void streamMax() {

        c.stream()
         .max(Comparator.comparingInt(car -> car.getPrice()))
         .ifPresent(car -> car.show());
    }

    //  Minimum Price Car

    public static void streamMin() {

        c.stream()
         .min(Comparator.comparingInt(car -> car.getPrice()))
         .ifPresent(car -> car.show());
    }

    //  Petrol Cars

    public static void streamPetrol() {

        c.stream()
         .filter(car -> car.getFuel() instanceof Petrol)
         .forEach(car -> car.show());
    }

    //  Diesel Cars

    public static void streamDiesel() {

        c.stream()
         .filter(car -> car.getFuel() instanceof Diesel)
         .forEach(car -> car.show());
    }

    //  CNG Cars

    public static void streamCng() {

        c.stream()
         .filter(car -> car.getFuel() instanceof Cng)
         .forEach(car -> car.show());
    }

    //  Low To High

    public static void streamAscending() {

        c.stream()
         .sorted(Comparator.comparingInt(car -> car.getPrice()))
         .forEach(car -> car.show());
    }

    //  High To Low

    public static void streamDescending() {

        c.stream()
         .sorted(
             Comparator.comparingInt((Car car) -> car.getPrice())
                       .reversed()
         )
         .forEach(car -> car.show());
    }


   
    // STREAM API MENU
  
    

    public static void optionUsingStream() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== STREAM API MENU =====");

            System.out.println("1. Stream Show All");
            System.out.println("2. Stream Total Price");
            System.out.println("3. Stream Average Price");
            System.out.println("4. Stream Count");
            System.out.println("5. Stream Maximum Price");
            System.out.println("6. Stream Minimum Price");
            System.out.println("7. Stream Petrol Cars");
            System.out.println("8. Stream Diesel Cars");
            System.out.println("9. Stream CNG Cars");
            System.out.println("10. Stream Ascending");
            System.out.println("11. Stream Descending");
            System.out.println("12. Exit");

            System.out.println("Enter Choice:");

            int n = sc.nextInt();

            switch (n) {

                case 1:
                    streamShowAll();
                    break;

                case 2:
                    streamTotal();
                    break;

                case 3:
                    streamAverage();
                    break;

                case 4:
                    streamCount();
                    break;

                case 5:
                    streamMax();
                    break;

                case 6:
                    streamMin();
                    break;

                case 7:
                    streamPetrol();
                    break;

                case 8:
                    streamDiesel();
                    break;

                case 9:
                    streamCng();
                    break;

                case 10:
                    streamAscending();
                    break;

                case 11:
                    streamDescending();
                    break;

                case 12:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
	
	
}
