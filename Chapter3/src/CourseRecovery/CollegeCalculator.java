package CourseRecovery;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.HashMap;

public class CollegeCalculator {
	
	// ANSI Colors
	
	public static final String ANSI_RESET = "\u001B[0m";
	public static final String ANSI_BLACK = "\u001B[30m";
	public static final String ANSI_RED = "\u001B[31m";
	public static final String ANSI_GREEN = "\u001B[32m";
	public static final String ANSI_YELLOW = "\u001B[33m";
	public static final String ANSI_BLUE = "\u001B[34m";
	public static final String ANSI_PURPLE = "\u001B[35m";
	public static final String ANSI_CYAN = "\u001B[36m";
	public static final String ANSI_WHITE = "\u001B[37m";
	
	static Scanner userInput = new Scanner(System.in);
	
	public static void switchColor(String ANSICode) {
		
		System.out.print(ANSICode);
		
	}
	
	public static void exitColor() {
		
		System.out.print(ANSI_RESET);
		
	}
	
	public static double getDouble(int min) {
		
		while (true) {
	
			String input = userInput.next();
			
			try {
				
				double value = Double.parseDouble(input);
				
				if (value <= min) {
					
					switchColor(ANSI_RED);
					
					System.out.printf("Invalid input, value has to be greater than %d.", min);
					
					exitColor();
					
					continue;
					
				}
				
				return value;
				
				
			} catch (InputMismatchException e) {
				
				if (input.equalsIgnoreCase("f")) {
					
					return -1;
				}
				
				switchColor(ANSI_RED);
				
				System.out.printf("%s Invalid input, input must be a number. %s", ANSI_RED, ANSI_RESET);
				
				exitColor();
				
			}
		
		
		}

	}
	
	public static String getName() {
		
		while (true) {
	
			String input = userInput.nextLine();
				
			if (input.isBlank() || input.isEmpty()) {
				
				switchColor(ANSI_RED);
				
				System.out.println("Name cannot be blank.");
				
				exitColor();
				
				continue;
				
			}
			
			if (input.equalsIgnoreCase("f")) {
				
				return "-1";
				
			}
			
			return input;
		
		}

	}
	
	public static boolean detectExit(double input) {
		
		if (input == -1) {
			
			return true;
			
		}
		
		return false;
		
	}
	
	public static boolean detectExit(String input) {
		
		if (input.equalsIgnoreCase("-1")) {
			
			return true;
			
		}
		
		return false;
		
	}
	
	public static boolean recordBook(HashMap<String, Double> Books) {
		
		switchColor(ANSI_YELLOW);
		
		System.out.println("Enter Name:");
		
		exitColor();
		
		String bookName = getName();
		
		switchColor(ANSI_YELLOW);
		
		System.out.println("Enter Value:");
		
		exitColor();
		
		double bookCost = getDouble(0);
		
		if (detectExit(bookName) || detectExit(bookCost)) {
			
			return false;
			
		}
		
		Books.put(bookName, bookCost);
		
		return true;
		
	}
	
	public static void printDivider() {
		
		System.out.println("-".repeat(50));
		
	}
	
	public static void main(String[] args) {
		
		// Expenditures
		
		HashMap<String, Double> Books = new HashMap<String, Double>();
		
		HashMap<String, Double> Supplies = new HashMap<String, Double>();
		
		HashMap<String, Double> Services = new HashMap<String, Double>();
		
		double Tuition = 0;
		
		double Food = 0;
		
		double Residency = 0;
		
		
		while (true) {
		
			System.out.println("COLLEGE COURSE CALCULATOR");
			
			printDivider();
			
			System.out.println("BOOKS:");
			
			System.out.println("Enter 'f' to cancel.");
			
			while (true) {
				
				if (!recordBook(Books)) {
					
					break;
					
				}
				
				
			}
			
		
		}
		
		
	}

}
