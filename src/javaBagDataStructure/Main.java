package javaBagDataStructure;

import java.util.Scanner;

public class Main {
	
	// Main method to add, deduct, count... etc items in bag
	public static void main(String[] args) {
		
		// Initialize Scanner
		Scanner scanner = new Scanner(System.in);
		
		// Create an instance of Bag
		Bag shoppingList = new Bag();
		
		
		while (true) {
			
		
			System.out.println("Please select an option:");
			System.out.println("1. Add items to the shopping list");
			System.out.println("2. Return number of a specific item in shopping list");
			System.out.println("3. Remove 1 of any item");
			System.out.println("4. Check whether the shopping list contains an item");
			System.out.println("5. Exit");
			
			try {
				int choice = scanner.nextInt();
				scanner.nextLine(); // Consume newline character
				System.out.println();
			
				switch (choice) {
					
				case 1:
					
					boolean addingItems = true;
							
					while (addingItems) {
						
						// Prompts user to add an item to the list or return to main menu
						System.out.println("Press 1 to add an item to the list or 2 to return to main menu");
						
						try {
							int choice2 = scanner.nextInt();
							scanner.nextLine();
							
							switch (choice2) {
							
							case 1:
								System.out.println("Enter an item to add to the list");
								String item = scanner.nextLine();
								shoppingList.add(item);
								System.out.println();
								System.out.println(item + " added to the list.");
								System.out.println();
								break;				
							
							
							case 2:
								System.out.println("Returning to main menu");
								System.out.println();
								addingItems = false; //Exit inner loop
								break;
								
							default:
                                System.out.println("Invalid choice! Please enter 1 or 2.");
                                System.out.println();
                                break;
							}					
								
						} catch (Exception e) {
				             System.out.println();
				             System.out.println("Invalid input! Please enter a valid option.");
				             scanner.nextLine(); // Consume invalid input
				             System.out.println();
							}
					}
					
					break; // Breaks out of outer switch case 1 and shows main menu
				
				default: 
					System.out.println("Goodbye");
					return;
				}
			} catch (Exception e) {
             System.out.println();
             System.out.println("Invalid input! Please enter a valid option.");
             scanner.nextLine(); // Consume invalid input
             System.out.println();
			}
		}
	}
}
				
			

