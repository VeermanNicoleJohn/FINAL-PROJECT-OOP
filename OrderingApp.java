import java.util.Scanner;

public class OrderingApp {
    static Scanner sc = new Scanner(System.in);
    static MenuItem[] menu = new MenuItem[4];
    static MenuItem lastOrderedItem = null;
static int lastOrderedQty = 0;   

    public static void main(String[] args) {
        loadSampleData();
        boolean running = true;

        while (running) {
            System.out.println("\n===================================");
            System.out.println("           MAIN MENU");
            System.out.println("===================================");
            System.out.println("[1] View Menu");
            System.out.println("[2] Place Order");
            System.out.println("[3] Cancel Last Order");
            System.out.println("[0] Exit");
            System.out.println("===================================");
            System.out.print("Choose: ");
            String choice = sc.nextLine();

            switch (choice) {
               case "1":
                  System.out.println("\n===================================");
                  System.out.println("          VIEWING MENU");
                  System.out.println("===================================");
                  for (MenuItem item : menu) {
                  item.displayInfo();
                  }
                  System.out.println("===================================");
                  System.out.print("Press Enter to go back to the main menu...");
                  sc.nextLine();
                  break;                
                case "2":
                    placeOrder();
                    break;
                case "3":
                    cancelOrder();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void placeOrder() {
         System.out.println("\n===================================");
         System.out.println("           PLACE ORDER");
         System.out.println("===================================");
        System.out.print("Enter Item Code: ");
        String code = sc.nextLine();

        MenuItem selectedItem = null;
        for (MenuItem item : menu) {
            if (item.getCode().equalsIgnoreCase(code)) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {
            System.out.println("Error: Item code not found.");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty;
        try {
          qty = Integer.parseInt(sc.nextLine());
          } catch (NumberFormatException e) {
          System.out.println("Error: Please enter a whole number.");
         return;
}

        if (qty <= 0) {
            System.out.println("Error: Quantity must be 1 or more.");
            return;
        }
        if (qty > selectedItem.getStock()) {
            System.out.println("Error: Not enough stock. Only " + selectedItem.getStock() + " left.");
            return;
        }

        // 1. Reduce Stock (Encapsulation)
        selectedItem.setStock(selectedItem.getStock() - qty);

        // 2. Compute Price (Polymorphism)
        double subtotal = selectedItem.computePrice(qty);

        // 3. Apply Discount (Interface)
        Discountable discounter = new Discountable() {
            @Override
            public double applyDiscount(double amount) {
                if (amount >= 500) return amount * 0.10; // 10% off if 500+
                return 0.0;
            }
        };
        double discount = discounter.applyDiscount(subtotal);
        double total = subtotal - discount;

        // 4. Print Receipt
        System.out.println("\n--- RECEIPT ---");
        System.out.println(selectedItem.getName() + " x" + qty + " = PHP " + subtotal);
        System.out.println("Discount: PHP " + discount);
        System.out.println("TOTAL: PHP " + total);
        System.out.println("---------------\n");

        // SAVE THE ORDER FOR CANCELLATION
    lastOrderedItem = selectedItem;
    lastOrderedQty = qty;
    } 
      static void cancelOrder() {
    System.out.println("\n--- CANCEL ORDER ---");
    if (lastOrderedItem == null) {
        System.out.println("Error: No recent order to cancel.");
        return;
    }
    // Add the stock back
    lastOrderedItem.setStock(lastOrderedItem.getStock() + lastOrderedQty);
    
    System.out.println("Successfully cancelled: " + lastOrderedItem.getName() + " x" + lastOrderedQty);
    System.out.println("Stock has been restored.");

    // Clear the memory so they can't cancel twice
    lastOrderedItem = null;
    lastOrderedQty = 0;
 }
    static void loadSampleData() {
        menu[0] = new Meal("M01", "Chicken Adobo", 70, 10);
        menu[1] = new Meal("M02", "Pork Sinigang", 80, 8);
        menu[2] = new Drink("D01", "Iced Tea", 25, 20);
        menu[3] = new Drink("D02", "Milk Tea", 55, 12);
    }
}