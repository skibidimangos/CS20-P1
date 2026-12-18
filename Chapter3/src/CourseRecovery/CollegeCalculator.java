package CourseRecovery;

import java.util.Map.Entry;
import java.util.Scanner;
import java.util.HashMap;

public class CollegeCalculator {

	
	public static interface AnsiCodes {

	    String RESET = "\u001B[0m";
	    String BLACK = "\u001B[30m";
	    String RED = "\u001B[31m";
		String GREEN = "\u001B[32m";
		String YELLOW = "\u001B[33m";
		String BLUE = "\u001B[34m";
		String PURPLE = "\u001B[35m";
		String CYAN = "\u001B[36m";
		String WHITE = "\u001B[37m";
		
	}
	

	
	static Scanner userInput = new Scanner(System.in);
	
	public static class Category {
		
		HashMap<String, Double> items = new HashMap<String,Double>();
		
		String name;
		
		double totalValue;
		
		public Category(String name) {
			
			this.name = name;
			
		}
		
		public void combineValues() {
			
			double total = 0;
			
			for (double value : items.values()) {
				
				total += value;
				
			}
			
			this.totalValue = total;
			
		}
		
		public void displayEntries() { // MultipleEntries only
			
			for (Entry<String,Double> entry: items.entrySet()) {
				
				String name = entry.getKey();
				
				double value = entry.getValue();
				
				System.out.printf("%s:%.2f\n", name, value);
				
			}
			
			
		}
		
		public void displayTotal() {
			
			System.out.printf("Total: %.2f\n", totalValue);
			
		}
		
		
	}
	
	public static void switchColor(String ANSICode) {
		
		System.out.print(ANSICode);
		
	}
	
	public static void exitColor() {
		
		System.out.print(AnsiCodes.RESET);
		
	}

	public static double getDouble(int min) {
		
		while (true) {
	
			String input = userInput.nextLine();
			
			try {
				
				double value = Double.parseDouble(input);
				
				if (value <= min) {
					
					switchColor(AnsiCodes.RED);
					
					System.out.printf("Invalid input, value has to be greater than %d.", min);
					
					exitColor();
					
					continue;
					
				}
				
				return value;
				
				
			} catch (NumberFormatException e) {
				
				if (input.equalsIgnoreCase("f")) {
					
					return -1;
				}
				
				switchColor(AnsiCodes.RED);
				
				System.out.println("Invalid input, input must be a number.");
				
				exitColor();
				
			}
		
		
		}

	}
	
	public static String getName() {
		
		while (true) {
	
			String input = userInput.nextLine();
				
			if (input.isBlank() || input.isEmpty()) {
				
				switchColor(AnsiCodes.RED);
				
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
		
		System.out.println("Enter Name:");
		
		exitColor();
		
		String itemName = getName();
		
		if (detectExit(itemName)) {
			
			return false;
			
		}
		
		System.out.println("Enter Value:");
		
		exitColor();
		
		double itemCost = getDouble(0);
		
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
		
		Category Books = new Category("BOOKS");

		Category Supplies = new Category("SUPPLIES");

		Category Services = new Category("SERVICES");

		Category Courses = new Category("COURSES");
		
		Category Food = new Category("FOOD");
		
		Category Residency = new Category("RESIDENCY");
		
		Category[] Expenses = {Books, Supplies, Services, Courses, Food, Residency};
		
		double totalExpense = 0;
		
		// Offsets
		
		Category Scholarships = new Category("SCHOLARSHIPS");
		
		Category Grants = new Category("GRANTS");
		
		Category Busaries = new Category("BUSARIES");
		
		Category Sponsorships = new Category("SPONSORSHIPS");
		
		Category[] Offsets = {Scholarships, Grants, Busaries, Sponsorships};
		
		double totalOffset = 0;
		
		System.out.println("COLLEGE COURSE CALCULATOR");
		
		printDivider();
		
		System.out.printf("There are %d categories\n", Expenses.length + Offsets.length);
		
		System.out.printf("%d Expenses:\n", Expenses.length);
		
		for (Category category : Expenses) {
			
			switchColor(AnsiCodes.RED);
			
			System.out.printf("%s\n", category.name);

			exitColor();
			
		}
		
		System.out.printf("%d Offsets:\n", Offsets.length);
		
		for (Category category : Offsets) {
			
			switchColor(AnsiCodes.GREEN);
			
			System.out.printf("%s\n", category.name);

			exitColor();
			
		}
		
		System.out.println("Enter anything to continue");
		
		userInput.nextLine();
		
		printDivider();
		
		while (true) {
			
			System.out.println("EXPENSES");
			
			printDivider();
			
			System.out.println("Enter 'f' to continue.");
			
			for (Category category : Expenses) {
				
				switchColor(AnsiCodes.YELLOW);
				
				System.out.printf("%s\n", category.name);
				
				exitColor();
			
				while (recordItem(category.items)) {}
				
				category.combineValues();
				
				totalExpense += category.totalValue;

				printDivider();
				
			}
			
			System.out.println("OFFSETS");
			
			for (Category category : Offsets) {
				
				switchColor(AnsiCodes.YELLOW);
				
				System.out.printf("%s\n", category.name);
				
				exitColor();
			
				while (recordItem(category.items)) {}
				
				category.combineValues();
				
				totalOffset += category.totalValue;

				printDivider();
				
			}
			
			System.out.println("EXPENSES");
			
			for (Category category : Expenses) {
				
				switchColor(AnsiCodes.YELLOW);
				
				System.out.printf("%s\n", category.name);
				
				exitColor();
				
				switchColor(AnsiCodes.RED);
				
				category.displayEntries();
				
				category.displayTotal();
				
				exitColor();

				printDivider();
				
			}
			
			System.out.println("OFFSETS");
			
			for (Category category : Offsets) {
				
				switchColor(AnsiCodes.YELLOW);
				
				System.out.printf("%s\n", category.name);
				
				exitColor();
				
				switchColor(AnsiCodes.GREEN);
				
				category.displayEntries();
				
				category.displayTotal();
				
				exitColor();

				printDivider();
				
			}
			
			System.out.printf("Expenses (%.2f) - Offsets (%.2f) = Total Cost (%.2f)\n", totalExpense, totalOffset, totalExpense - totalOffset);
			
			System.out.println("Enter anything to start again");
			
			userInput.nextLine();
		
		}
		
		
	}

}
