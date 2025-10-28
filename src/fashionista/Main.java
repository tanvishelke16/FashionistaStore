package fashionista;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static GarmentOperation ops = new GarmentOperation();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        preloadSampleData();
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    handleAddGarment();
                    break;
                case "2":
                    handleListGarments();
                    break;
                case "3":
                    handleSearchGarment();
                    break;
                case "4":
                    handleUpdateStock();
                    break;
                case "5":
                    handleProcessOrder();
                    break;
                case "6":
                    handleRemoveGarment();
                    break;
                case "7":
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("=== Fashionista Store - Garment Management ===");
        System.out.println("1. Add Garment");
        System.out.println("2. List All Garments");
        System.out.println("3. Search Garments (by name/type)");
        System.out.println("4. Update Stock");
        System.out.println("5. Process Order");
        System.out.println("6. Remove Garment");
        System.out.println("7. Exit");
    }

    private static void handleAddGarment() {
        System.out.print("Enter garment name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter garment type (e.g., Shirt, Dress): ");
        String type = sc.nextLine().trim();
        int stock = readInt("Enter initial stock (integer): ");
        double price = readDouble("Enter price (e.g., 799.99): ");
        Garment g = ops.addGarment(name, type, stock, price);
        System.out.println("Garment added successfully: " + g);
    }

    private static void handleListGarments() {
        List<Garment> all = ops.listGarments();
        if (all.isEmpty()) {
            System.out.println("No garments in inventory.");
            return;
        }
        System.out.println("Inventory:");
        for (Garment g : all) System.out.println(g);
    }

    private static void handleSearchGarment() {
        System.out.print("Enter search keyword (name or type): ");
        String keyword = sc.nextLine().trim();
        List<Garment> res = ops.search(keyword);
        if (res.isEmpty()) {
            System.out.println("No garments match your search.");
            return;
        }
        System.out.println("Search results:");
        for (Garment g : res) System.out.println(g);
    }

    private static void handleUpdateStock() {
        int id = readInt("Enter garment ID to update: ");
        int newStock = readInt("Enter new stock quantity: ");
        boolean ok = ops.updateStock(id, newStock);
        System.out.println(ok ? "Stock updated successfully." : "Garment with ID " + id + " not found.");
    }

    private static void handleProcessOrder() {
        int id = readInt("Enter garment ID to order: ");
        int qty = readInt("Enter quantity to purchase: ");
        boolean ok = ops.processOrder(id, qty);
        System.out.println(ok ? "Order processed. Thank you!" : "Order failed - insufficient stock or invalid ID.");
    }

    private static void handleRemoveGarment() {
        int id = readInt("Enter garment ID to remove: ");
        boolean ok = ops.removeGarment(id);
        System.out.println(ok ? "Garment removed successfully." : "Garment with ID " + id + " not found.");
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (e.g., 499.99).");
            }
        }
    }

    private static void preloadSampleData() {
        ops.addGarment("Classic White Shirt", "Shirt", 25, 999.0);
        ops.addGarment("Blue Denim Jeans", "Pants", 18, 1499.0);
        ops.addGarment("Floral Summer Dress", "Dress", 12, 1299.0);
    }
}
