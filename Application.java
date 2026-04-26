
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class Application {
    
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static Scanner input = new Scanner(System.in);
    private static ArrayList<Product> inventory = new ArrayList<>(); // Use an ArrayList to store the products
    private static ArrayList<Product> cart = new ArrayList<>(); // Use an ArrayList to store cartitems
    static int centralClothingID = 103;
    static int centralElectronicsID = 203;
	private static double totalTakings = 0;
	private static DecimalFormat currency = new DecimalFormat("€0.00");
    
    public static void main(String[] args) {
        prePopulate();
        mainMenu();
    }
	
    private static void mainMenu() {
    	 System.out.println("Press 1 for Product menu");
    	 System.out.println("Press 2 for Sales menu");
    	 System.out.println("Press x to Exit");
    	 
    	 String choice = input.next();
    	 choice = choice.toLowerCase();
    	 
    	 switch (choice) {
         case "1": {
             salesMenu();
             break;
         }
         case "2": {
             productMenu();
             break;
         }
         case "x": {
        	 System.out.println("Shutting Down.");
        	 System.exit(0);
             break;
         }
         default:{
        	 System.out.println("Invalid Choice. Try again");}
         }
    	 
    	 mainMenu();
	}


	private static void productMenu() {
		
		System.out.println("*********************************************");
        System.out.println("Press 1 to Add a Product to the Cart");
        System.out.println("Press 2 to Remove a Product from the Cart");
        System.out.println("Press 3 to View Cart");
        System.out.println("Press 4 to Edit Cart");
        System.out.println("Press 5 to Checkout");
        System.out.println("Press m to go back to main menu");
        System.out.println("*********************************************");

        String choice = input.next();
        choice = choice.toLowerCase();

        switch (choice) {
        	case "1": {
        		addToCart();
        		break;
        	}
            case "2": {
            	removeProductFromCart();
                break;
            }
            case "3": {
                viewCart();
                break;
            }
            case "4": {
                editCart();
                break;
            }
            case "5": {
                checkOut();
                break;
            }
            case "m": {
                mainMenu();
                break;
            }
            default: {
                System.out.println("Invalid Choice. Try Again");
            }
        }
		
        productMenu();
    }

		
	private static void removeProductFromCart() {
		    viewCart();

		    System.out.println("Enter the id of the product you want to remove from the cart:");
		    int chosenProduct = input.nextInt();

		    // Find the item in the cart using the product ID
		    Product itemToRemove = null;
		    for (Product cartItem : cart) {
		        if (chosenProduct == cartItem.getProductID()) {
		            itemToRemove = cartItem;
		            break;
		        }
		    }

		    // If the item is found, remove it from the cart
		    if (itemToRemove != null) {
		        cart.remove(itemToRemove);
		        System.out.println(itemToRemove.getProductName() + " has been removed from the cart.");
		    } else {
		        System.out.println("Product not found in the cart.");
		    }
		}


	private static void editCart() {
		if (cart.isEmpty()) {
	        System.out.println("Your cart is empty. Please add items before editing the cart.");
	        return;
	    }

	    System.out.println("Enter the product ID of the item in the cart you want to edit:");
	    viewCart();
	    int productId = input.nextInt();
	    Product toEdit = null;

	    for (Product cartItem : cart) {
	        if (cartItem.getProductID() == productId) {
	            toEdit = cartItem;
	            break;
	        }
	    }

	    if (toEdit == null) {
	        System.out.println("Product not found in the cart.");
	        return;
	    }

	    System.out.println("Press 1 to edit the quantity");

	    String choice = input.next();

	    switch (choice) {
	        case "1": {
	            System.out.println("Enter the new quantity to replace " + toEdit.getProductQty());
	            toEdit.setProductQty(input.nextInt());
	            break;
	        }
	        default: {
	            System.out.println("Invalid choice");
	            break;
	        }
	    }
	}

	private static void viewCart() {
	    System.out.println("*****************************************");
	    System.out.println("Items in your cart:");

	    if (cart.isEmpty()) {
	        System.out.println("Your cart is empty.");
	    } else {
	        for (Product cartItem : cart) {
	            System.out.print("ID: " + cartItem.getProductID());
	            System.out.print(" | Name: " + cartItem.getProductName());
	            System.out.print(" | Price: €" + cartItem.getPrice());
	            System.out.println(" | Quantity: " + cartItem.getProductQty());
	        }
	    }
	    System.out.println("*****************************************");
	}

	private static void checkOut() {
		
		// Check if the cart is empty
	    if (cart.isEmpty()) {
	        System.out.println("Your cart is empty. Please add items before checking out.");
	        return;
	    }
		
		double transactionPrice = 0;
		for (Product cartItem: cart) {
			transactionPrice = transactionPrice + (cartItem.getPrice()*cartItem.getProductQty());
		}
		System.out.println("Current cart total is: " + transactionPrice);
		
		System.out.println("Transaction Price is: " + currency.format(transactionPrice));
		System.out.println("Please enter payment");
		double moneyEntered = input.nextDouble(); //Holds money entered into machine
		
		while(moneyEntered<transactionPrice)
		{
			double balance = transactionPrice - moneyEntered;
			System.out.println("Balance Remaining: " + currency.format(balance));
			System.out.println("Please enter remaining balance.");
			moneyEntered = moneyEntered + input.nextDouble();
		}
		System.out.println("Transaction Successful. To be Delivered.");
		if(moneyEntered>transactionPrice)
		{
			double change = moneyEntered - transactionPrice;
			System.out.println("Change due: " + currency.format(change));
		}
		
		totalTakings = totalTakings + transactionPrice;
		
	}

	private static void addToCart() {
		viewProducts();
		System.out.println("Enter id of product to add to cart");
		int chosenProduct = input.nextInt();
		
		
		for(Product stockItem: inventory) {
			if(chosenProduct==stockItem.getProductID()) {
				System.out.println("You have chosen a " + stockItem.getProductName());
				Product cartItem = new Product();
				cartItem.setProductID(stockItem.getProductID());
				cartItem.setProductName(stockItem.getProductName());
				cartItem.setPrice(stockItem.getPrice());
				cartItem.setProductQty(stockItem.getProductQty());
				System.out.println("How many units do you wish to purchase?");
				cartItem.setProductQty(input.nextInt());
				cart.add(cartItem);
				System.out.println(cartItem.getProductName() + " added to cart.");
			}
		}
		
		double transactionPrice = 0;
		for (Product cartItem: cart) {
			transactionPrice = transactionPrice + (cartItem.getPrice()*cartItem.getProductQty());
		}
		System.out.println("Current cart total is: " + transactionPrice);
	}

private static void salesMenu() {
	System.out.println("*********************************************");
    System.out.println("Press 1 to Create a Product");
    System.out.println("Press 2 to Edit a Product");
    System.out.println("Press 3 to Find a Product");
    System.out.println("Press 4 to view a Product");
    System.out.println("Press 5 to Remove a Product");
    System.out.println("Press 6 to Print all Products");
    System.out.println("Press 7 to Print all Clothing");
    System.out.println("Press 8 to Print all Electronics");
    System.out.println("Press m to Return to Main Menu");
    System.out.println("*********************************************");

    String choice = input.next();

    switch (choice) {
        case "1": {
            try {
                addProduct();
            } catch (Exception e) {
                System.out.println("found an error");
            }
            break;
        }
        case "2": {
            editProduct();
            break;
        }
        case "3": {
            findProduct();
            break;
        }
        case "4": {
            viewProducts();
            break;
        }
        case "5": {
            removeProduct();
            break;
        }
        case "6": {
            printProducts();
            break;
        }
        case "7": {
            printClothing();
            break;
        }
        case "8": {
        	printElectronics();
        	break;
        }
        case "m": {
            mainMenu();
            break;
        }
        default: {
            System.out.println("Invalid Choice");
            break;
        }
    }
}

private static void addProduct() throws Exception {
	System.out.println("*********************************************");
    System.out.println("Press 1 to add a Electronic Product");
    System.out.println("Press 2 to adde a Clothing Product");
    System.out.println("Press 3 to return");
    System.out.println("*********************************************");

    String choice = input.next();

    switch (choice) {
        case "1": {
            Electronics e = new Electronics();
            e.setProductID(centralElectronicsID);
            centralElectronicsID++;
            
            System.out.println("Enter Name of Electronic product");
            e.setProductName(reader.readLine());
            
            System.out.println("Enter Electronic Brand");
            e.setBrand(reader.readLine());
            
            System.out.println("Enter Electronic Model");
            e.setModel(reader.readLine());
            
            System.out.println("Enter Price for the product");
            e.setPrice(input.nextDouble());
            
            System.out.println("Enter Quantity of the product");
            e.setProductQty(input.nextInt());
            
            inventory.add(e);
            
            System.out.println("Product added");
            break;
        }
        case "2": {
        	Clothing c = new Clothing();
            c.setProductID(centralClothingID);
            centralClothingID++;
            
            System.out.println("Enter Name of clothing product");
            c.setProductName(reader.readLine());
            
            System.out.println("Enter Clothing Size");
            c.setSize(reader.readLine());
            
            System.out.println("Enter Clothing Color");
            c.setColor(reader.readLine());
            
            System.out.println("Enter Price for the product");
            c.setPrice(input.nextDouble());
            
            System.out.println("Enter Quantity of the product");
            c.setProductQty(input.nextInt());
            
            inventory.add(c);
            
            System.out.println("Product added");
            break;
        }
        case "3": {
            salesMenu();
            break;
        }
    }
}

private static void editProduct() {
    Product toEdit = findProduct();
    
    System.out.println("*********************************************");
    System.out.println("Press 1 to edit name");
    System.out.println("Press 2 to edit price");
    System.out.println("Press 3 to edit quantity");
    System.out.println("Press 4 to return");
    System.out.println("*********************************************");

    String choice = input.next();

    switch (choice) {
        case "1": {
            System.out.println("Enter new name to replace " + toEdit.getProductName());
            toEdit.setProductName(input.next());
            break;
        }
        case "2": {
            System.out.println("Enter new price to replace " + toEdit.getPrice());
            toEdit.setPrice(input.nextDouble());
            break;
        }
        case "3": {
        	System.out.println("Enter new quantity" + toEdit.getProductQty());
        	toEdit.setProductQty(input.nextInt());
            salesMenu();
            break;
        }
        case "4": {
            salesMenu();
            break;
        }
        default: {
            System.out.println("Invalid choice");
            break;
        }
    }
}

private static Product findProduct() {
    printProducts();
    System.out.println("Enter ID of Product");

    int chosenID = input.nextInt();
    boolean isFound = false;

    Product foundProduct = null;

    for (Product p : inventory) {
        if (chosenID == p.getProductID()) {
            foundProduct = p;
            isFound = true;
        }
    }

    if (!isFound) {
        System.out.println("No ID found. Try again.");
        return findProduct();
    }

    return foundProduct;
}

private static void removeProduct() {
    Product foundProduct = findProduct();
    inventory.remove(foundProduct);
    System.out.println(foundProduct.getProductName() + " has been removed ");
}

/*
 * Example of Casting
 */
private static void printElectronics() {
    for (Product p : inventory) {
    	if(Electronics.class.equals(p.getClass()))
    	{
    	Electronics e = (Electronics)p;	
    	
    	System.out.println("******************Electronics***********************");
        System.out.println("\t" + "Product ID: " + p.getProductID());
        System.out.println("\t" + "Name: " + e.getProductName());
        System.out.println("\t" + "Price: " + e.getPrice());
        System.out.println("\t" + "Quantity: " + e.getProductQty());
        System.out.println("\t" + "Brand: " + e.getBrand());
        System.out.println("\t" + "Model: " + e.getModel());
        System.out.println("*********************************************");
    	}
    }
}

private static void printClothing() {
    for (Product p : inventory) {
    	if(Clothing.class.equals(p.getClass()))
    	{
    	Clothing c = (Clothing)p;	
    	
    	System.out.println("*****************Clothing************************");
        System.out.println("\t" + "Product ID: " + p.getProductID());
        System.out.println("\t" + "Name: " + c.getProductName());
        System.out.println("\t" + "Price: " + c.getPrice());
        System.out.println("\t" + "Quantity: " + c.getProductQty());
        System.out.println("\t" + "Color: " + c.getColor());
        System.out.println("\t" + "Size: " + c.getSize());
        System.out.println("*********************************************");
    	}
    }
}

private static void printProducts() {
    for (Product p : inventory) {
    	System.out.println("*********************************************");
        System.out.println("\t" + "Product ID: " + p.getProductID());
        System.out.println("\t" + "Name: " + p.getProductName());
        System.out.println("\t" + "Price: " + p.getPrice());
        System.out.println("\t" + "Quantity: " + p.getProductQty());
        System.out.println("*********************************************");
   
    }
}

private static void viewProducts() {
    for (Product p : inventory) {
    	System.out.println("*********************************************");
        System.out.println("\t" + "Product ID: " + p.getProductID());
        System.out.println("\t" + "Name: " + p.getProductName());
        System.out.println("\t" + "Price: " + p.getPrice());
        System.out.println("\t" + "Quantity: " + p.getProductQty());
        System.out.println("*********************************************");
    }
}


private static void prePopulate() {
    Clothing clothing1 = new Clothing(101, "T-Shirt", 19.99, 5, "M", "Red");
    Clothing clothing2 = new Clothing(102, "Jeans", 49.99, 5, "L", "Blue");
    Electronics electronics1 = new Electronics(201, "Headphones", 39.99, 5, "Sony", "Wired");
    Electronics electronics2 = new Electronics(202, "Smartphone", 299.99, 5, "Samsung", "Android");

    inventory.add(clothing1);
    inventory.add(clothing2);
    inventory.add(electronics1);
    inventory.add(electronics2);
	}
}

