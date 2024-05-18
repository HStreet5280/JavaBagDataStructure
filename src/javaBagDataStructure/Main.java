package javaBagDataStructure;

import java.util.Scanner;

public class Main {
	
	// Main method to call methods to add, deduct, count... etc items in bag
	public static void main(String[] args) {
		
		// Initialize Scanner
		Scanner scanner = new Scanner(System.in);
		
		// Create an instance of Bag
		Bag shoppingList = new Bag();
		
		// Menu to select operation
		while (true) {
			
		
			System.out.println("Please select an option:");
			System.out.println("1. Add items to the basket");
			System.out.println("2. Print all items and quatities in the basket");
			System.out.println("3. Return number of a specific item in basket");
			System.out.println("4. Remove 1 of any item");
			System.out.println("5. Check whether the basket contains an item");
			System.out.println("6. Exit");
			
			try {
				int choice = scanner.nextInt();
				scanner.nextLine(); // Consume newline character
				System.out.println();
			
				switch (choice) {
				
				// Choice 1, adding items to the bag
				case 1:
					
					boolean addingItems = true;
							
					while (addingItems) {
						
						// Prompts user to add an item to the list or return to main menu
						System.out.println("Press 1 to add an item to the list or 2 to return to main menu");
						
						try {
							int choice2 = scanner.nextInt();
							scanner.nextLine();
							System.out.println();
							
							switch (choice2) {
							
							// Calls add method to add items
							case 1:
								System.out.println("Enter an item to add to the basket");
								String item = scanner.nextLine();
								shoppingList.add(item);
								System.out.println();
								System.out.println(item + " added to the basket.");
								System.out.println();
								break;				
							
							// Returns to main menu
							case 2:
								System.out.println("Returning to main menu");
								System.out.println();
								addingItems = false; //Exit inner loop
								break;
								
							default:
								System.out.println();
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
					
				// Prints all items and quantities in the bag
				case 2:
					
					shoppingList.print(); // Calls print method
					System.out.println();
					break;
				
				// Calls count method on specific item
				case 3: 
					
					System.out.println("Enter the item to count: ");
					String countItem = scanner.nextLine();
					int count = shoppingList.count(countItem);
					System.out.println();
					System.out.println(count + " " + countItem + "(s) in the basket.");
					System.out.println();
					break;
					
				// Calls remove method to remove 1 of specified item from list
				case 4:
					
					System.out.println("Enter an item you would like to remove 1 of: ");
					String removeItem = scanner.nextLine();
					System.out.println();
					shoppingList.remove(removeItem); // Calls remove method
					int removeCount = shoppingList.count(removeItem); // calls count method for output statements
					System.out.println("1 " + removeItem + " was removed from the basket.");
					System.out.println(removeCount + " " + removeItem + "(s) remain in the basket." );
					System.out.println();
					break;
				
				// Calls method to check whether an item is in the bag
				case 5: 
					
					System.out.println("What item would you like to check is in your basket?");
					String findItem = scanner.nextLine();
					System.out.println();
					boolean containsItem = shoppingList.contains(findItem);
					
					// Gives appropriate response depending on if item is in bag or not
					if (containsItem) {
						System.out.println(findItem + " is in your basket.");
					} else {
						System.out.println(findItem + " is not in your basket.");
					}
					
					System.out.println();
					
					break;					
				
					// Exits the program
				case 6:
					
					System.out.println("Goodbye!");
					return;
					
				default: 
					System.out.println("Please enter a number 1-6.");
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
	}
}
				
			

