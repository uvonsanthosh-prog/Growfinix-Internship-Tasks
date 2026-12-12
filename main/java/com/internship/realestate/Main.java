package com.internship.realestate;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final PropertyManager MANAGER = new PropertyManager();
    private static final NumberFormat CURRENCY = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("       REAL ESTATE PROPERTY MANAGER");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addProperty();
                    case 2 -> displayProperties(MANAGER.getAllProperties());
                    case 3 -> searchProperty();
                    case 4 -> updateProperty();
                    case 5 -> deleteProperty();
                    case 6 -> filterByPrice();
                    case 7 -> filterByCity();
                    case 8 -> sortByPrice();
                    case 9 -> showStatistics();
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for using the Property Manager. Goodbye!");
                    }
                    default -> System.out.println("Invalid option. Choose 0 to 9.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. Add property");
        System.out.println("2. View all properties");
        System.out.println("3. Search property by ID");
        System.out.println("4. Update property");
        System.out.println("5. Delete property");
        System.out.println("6. Filter by price range");
        System.out.println("7. Filter by city");
        System.out.println("8. Sort by price");
        System.out.println("9. Property statistics");
        System.out.println("0. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void addProperty() {
        String title = readText("Property title: ");
        String city = readText("City: ");
        String address = readText("Address/area: ");
        double price = readDouble("Price (INR): ");
        PropertyType type = readType();
        int bedrooms = readInt("Number of bedrooms (0 for land): ");
        boolean available = readYesNo("Is it available? (y/n): ");
        Property property = MANAGER.addProperty(title, city, address, price, type, bedrooms, available);
        System.out.println("Property added successfully. Assigned ID: " + property.id());
    }

    private static void searchProperty() {
        int id = readInt("Enter property ID: ");
        MANAGER.findById(id).ifPresentOrElse(
                Main::printProperty,
                () -> System.out.println("No property found with ID " + id + "."));
    }

    private static void updateProperty() {
        int id = readInt("Enter the ID to update: ");
        if (MANAGER.findById(id).isEmpty()) {
            System.out.println("Property not found.");
            return;
        }
        System.out.println("Enter the replacement details:");
        String title = readText("Property title: ");
        String city = readText("City: ");
        String address = readText("Address/area: ");
        double price = readDouble("Price (INR): ");
        PropertyType type = readType();
        int bedrooms = readInt("Number of bedrooms (0 for land): ");
        boolean available = readYesNo("Is it available? (y/n): ");
        MANAGER.updateProperty(id, title, city, address, price, type, bedrooms, available);
        System.out.println("Property updated successfully.");
    }

    private static void deleteProperty() {
        int id = readInt("Enter property ID to delete: ");
        System.out.println(MANAGER.deleteProperty(id)
                ? "Property deleted successfully."
                : "Property not found.");
    }

    private static void filterByPrice() {
        double min = readDouble("Minimum price (INR): ");
        double max = readDouble("Maximum price (INR): ");
        displayProperties(MANAGER.filterByPrice(min, max));
    }

    private static void filterByCity() {
        String city = readText("Enter city: ");
        displayProperties(MANAGER.filterByCity(city));
    }

    private static void sortByPrice() {
        boolean ascending = readYesNo("Sort low-to-high? (y/n): ");
        displayProperties(MANAGER.sortByPrice(ascending));
    }

    private static void showStatistics() {
        System.out.println("Total listings : " + MANAGER.getPropertyCount());
        System.out.println("Average price  : " + CURRENCY.format(MANAGER.getAveragePrice()));
    }

    private static void displayProperties(List<Property> properties) {
        if (properties.isEmpty()) {
            System.out.println("No matching properties found.");
            return;
        }
        System.out.println("\nFound " + properties.size() + " property/properties:");
        System.out.printf("%-4s %-18s %-15s %-16s %-15s %-12s %-5s %-10s%n",
                "ID", "TITLE", "CITY", "ADDRESS", "PRICE", "TYPE", "BED", "AVAILABLE");
        System.out.println("-".repeat(105));
        for (Property p : properties) {
            System.out.printf("%-4d %-18s %-15s %-16s %-15s %-12s %-5d %-10s%n",
                    p.id(), shorten(p.title(), 17), shorten(p.city(), 14),
                    shorten(p.address(), 15), CURRENCY.format(p.price()),
                    p.type(), p.bedrooms(), p.available() ? "Yes" : "No");
        }
    }

    private static void printProperty(Property p) {
        System.out.println("\nProperty Details");
        System.out.println("ID        : " + p.id());
        System.out.println("Title     : " + p.title());
        System.out.println("City      : " + p.city());
        System.out.println("Address   : " + p.address());
        System.out.println("Price     : " + CURRENCY.format(p.price()));
        System.out.println("Type      : " + p.type());
        System.out.println("Bedrooms  : " + p.bedrooms());
        System.out.println("Available : " + (p.available() ? "Yes" : "No"));
    }

    private static PropertyType readType() {
        while (true) {
            System.out.println("Types: HOUSE, APARTMENT, VILLA, LAND, COMMERCIAL");
            try {
                return PropertyType.valueOf(readText("Property type: ").toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid type. Please try again.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(SCANNER.nextLine().trim());
                if (Double.isFinite(value) && value > 0) return value;
            } catch (NumberFormatException ignored) {
                // Show the same friendly validation message below.
            }
            System.out.println("Please enter a valid amount greater than zero.");
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim().toLowerCase(Locale.ROOT);
            if (value.equals("y") || value.equals("yes")) return true;
            if (value.equals("n") || value.equals("no")) return false;
            System.out.println("Please enter y or n.");
        }
    }

    private static String shorten(String value, int maxLength) {
        return value.length() <= maxLength ? value : value.substring(0, maxLength - 1) + "…";
    }
}
