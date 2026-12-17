package CourseRecovery;

import java.util.InputMismatchException;
import java.util.Map.Entry;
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
	
	public static class Category {
		
		HashMap<String, Double> items = new HashMap<String,Double>();
		
		String name;
		
		boolean multipleEntries;
		
		double totalValue;
		
		public Category(String name, boolean multipleEntries) {
			
			this.name = name;
			
			this.multipleEntries = multipleEntries;
			
		}
		
		public void combineValues() {
			
			double total = 0;
			
			for (double value : items.values()) {
				
				total += value;
				
			}
			
			this.totalValue = total;
			
		}
		
	}
	
	public static void switchColor(String ANSICode) {
		
		System.out.print(ANSICode);
		
	}
	
	public static void exitColor() {
		
		System.out.print(ANSI_RESET);
		
	}

	public static double getDouble(int min, boolean multipleEntries) {
		
		while (true) {
	
			String input = userInput.nextLine();
			
			try {
				
				double value = Double.parseDouble(input);
				
				if (value <= min) {
					
					switchColor(ANSI_RED);
					
					System.out.printf("Invalid input, value has to be greater than %d.", min);
					
					exitColor();
					
					continue;
					
				}
				
				return value;
				
				
			} catch (NumberFormatException e) {
				
				if (input.equalsIgnoreCase("f") && multipleEntries) {
					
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
	
	public static boolean recordItem(HashMap<String, Double> itemHashMap) {
		
		switchColor(ANSI_YELLOW);
		
		System.out.println("Enter Name:");
		
		exitColor();
		
		String itemName = getName();
		
		if (detectExit(itemName)) {
			
			return false;
			
		}
		
		switchColor(ANSI_YELLOW);
		
		System.out.println("Enter Value:");
		
		exitColor();
		
		double itemCost = getDouble(0, true);
		
		if (detectExit(itemCost)) {
			
			return false;
			
		}

		itemHashMap.put(itemName, itemCost);
		
		return true;
		
	}
	
	
	public static void printDivider() {
		
		System.out.println("-".repeat(50));
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		// Expenditures
		
		Category Books = new Category("Books", true);

		Category Supplies = new Category("Supplies", true);

		Category Services = new Category("Services", true);

		Category Courses = new Category("Courses", false);
		
		Category Food = new Category("Food", false);
		
		Category Residency = new Category("Residency", false);
		
		Category[] Expenses = {Books, Supplies, Services, Courses, Food, Residency};
		
		// Offsets
		
		Category Scholarships = new Category("Scholarships", true);
		
		Category Grants = new Category("Grants", true);
		
		Category Busaries = new Category("Busaries", true);
		
		Category Sponsorships = new Category("Sponsorships", true);
		
		Category[] Offsets = {Scholarships, Grants, Busaries, Sponsorships};
		
		
		
		while (true) {
		
			System.out.println("COLLEGE COURSE CALCULATOR");
			
			printDivider();
			
			for (Category category : Expenses) {
				
				System.out.printf("%s:\n", category.name);
				
				if (category.multipleEntries) {
					
					System.out.println("Enter 'f' to continue.");
				
					while (recordItem(category.items)) {}
					
					category.combineValues();
					
				} else {
					
					category.totalValue = getDouble(0, false);
					
				}

				printDivider();
				
			}
		
		}
		
		
	}

}
