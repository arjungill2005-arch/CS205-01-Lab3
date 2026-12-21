package edu.monmouth.finallab;
import edu.monmouth.car.Car;
import edu.monmouth.car.ReverseEngineSize;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.*;

public class FinalLab {

    public static void main(String[] args) {
	// validate there is 1 and only 1 cmd arg
		if (args.length != FinalLabConstants.REQUIRED_ARGS) {
			System.err.println("Error: "+ "(exactly one argument required, received " + args.length + ")");
			System.exit(FinalLabConstants.EXIT_INVALID_ARGS);
		}

		// redirect stdout & stderr to cmd arg provided
		try {
			PrintStream fileOut = new PrintStream(args[0]);
			System.setOut(fileOut);
			System.setErr(fileOut);
		} catch (FileNotFoundException e) {
			System.err.println("Cannot open output file '" + args[0] + "': " + e.getMessage());
			System.exit(FinalLabConstants.EXIT_FILE_ERROR);
		}
	
	// create Car objects for later use
	Car car1 = new Car(5, "Ford", "F-150");
	Car car2 = new Car(2, "Ford", "Mustang");
	Car car3 = new Car(3, "Honda", "Civic");
	Car car4 = new Car(4, "Honda", "Accord");
	Car car5 = new Car(6, "Chevy", "Silverado");
	Car car6 = new Car(5, "Dodge", "Ram");
	Car car7 = new Car(4, "GMC", "Sierra");
	Car car8 = new Car(2, "Toyota", "Rav-4");
	Car car9 = new Car(5, "Toyota", "Tacoma"); // findMeToo
	Car car10 = new Car(7, "Honda", "CR-V");
	// findMe
	Car findMe = new Car(99, "Toyota", "Camry");
	Car findMeToo = new Car(5, "Toyota", "Tacoma"); // this is car9
	
	// Verify hashCode, equals & compareTo methods are consistent using
	// Car objects that are the same and different
		System.out.println("=== HashCode, Equals, and CompareTo Check ===");

		System.out.println(car1 + " vs " + car6);
		System.out.println("equals: " + car1.equals(car6));
		System.out.println("compareTo: " + car1.compareTo(car6));
		System.out.println("hashCodes equal: " + (car1.hashCode() == car6.hashCode()));
		System.out.println();
		// Compare Engine Sizes
		System.out.println("=== EngineSize Check ===");
		System.out.println(car1 + " vs " + car2);
		System.out.println("equals: " + car1.equals(car2));
		System.out.println("compareTo: " + car1.compareTo(car2));
		System.out.println("hashCodes equal: " + (car1.hashCode() == car2.hashCode()));
		System.out.println();

	// create an array to house 10 Car objects-fill the array with
	// the 10 Car objects above (all except the findMe & findMeToo objects)
		Car[] cars = new Car[FinalLabConstants.MAX_CARS];
		cars[0] = car1;
		cars[1] = car2;
		cars[2] = car3;
		cars[3] = car4;
		cars[4] = car5;
		cars[5] = car6;
		cars[6] = car7;
		cars[7] = car8;
		cars[8] = car9;
		cars[9] = car10;

	// print all elements in the array
		System.out.println("=== Car Array (no findMe or findMeToo) ===");
		for (Car car: cars) {
			System.out.println(car);
		}
		System.out.println(); //gap
	// order the array using Car's natural ordering
	// print the array proving the elements are ordered ascendingly
		Arrays.sort(cars);
		System.out.println("=== Array Ascending Order === ");
		for (Car car : cars) {
			System.out.println(car);
		}
		System.out.println(); // gap
	
	// Create a HashSet that can house Car objects
		Set<Car> carSet = new HashSet<>();
	// fill the HashSet with all objects in the array
		for (Car car : cars) {
			carSet.add(car);
		}
	// using a HashSet method print whether the findMe and 
	//    findMeToo objects are in the HashSet
		System.out.println("=== Contains findMe and findMeToo? ===");
		System.out.println("findMe: " + carSet.contains(findMe));
		System.out.println("findMeToo: " + carSet.contains(findMeToo));
		System.out.println(); // gap
		
	// create a PriorityQueue that can house Car objects
	//  pass in the HashSet to the PriorityQueue constructor
		Queue<Car> carQueue = new PriorityQueue<>(carSet);
	// print the return value from PriorityQueue's poll()
		System.out.println("=== PriorityQueue's poll() ===");
		System.out.println(carQueue.poll());
		System.out.println(); // gap
	// create a class named ReverseEngineSize that implements Comparator
	//  this class will order engineSize in reverse 
	
	// create another PriorityQueue specifying ReverseEngineSize
		Queue<Car> carQueue2 = new PriorityQueue<>(new ReverseEngineSize());
		carQueue2.addAll(carSet);
	// print the return value from PriorityQueue's poll()
		System.out.println("=== ReverseEngineSize PQ (greatest EngineSize === ");
		System.out.println(carQueue2.poll());

    }

}

