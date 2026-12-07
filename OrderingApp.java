import java.util.Scanner;

public class OrderingApp {
    static Scanner sc = new Scanner(System.in);
    static MenuItem[] menu = new MenuItem[4];

    public static void main(String[] args) {
        loadSampleData();
        boolean running = true;

        while (running) {
            System.out.println("\n[1] View menu  [0] Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    for (MenuItem item : menu) {
                        item.displayInfo();
                    }
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void loadSampleData() {
        menu[0] = new Meal("M01", "Chicken Adobo", 70, 10);
        menu[1] = new Meal("M02", "Pork Sinigang", 80, 8);
        menu[2] = new Drink("D01", "Iced Tea", 25, 20);
        menu[3] = new Drink("D02", "Milk Tea", 55, 12);
    }
}
