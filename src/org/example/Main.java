package org.example;

import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1:
                        addItem();
                        break;
                    case 2:
                        addMember();
                        break;
                    case 3:
                        borrowItem();
                        break;
                    case 4:
                        returnItem();
                        break;
                    case 5:
                        library.listCatalog();
                        break;
                    case 6:
                        library.printReport();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    case 8:
                        searchItem();
                        break;
                    case 9:
                        library.listAvailableItems();
                        break;
                    default:
                        System.out.println("Please choose a number from 1 to 9.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid data: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("===== Library Lending System =====");
        System.out.println("1. Add Item");
        System.out.println("2. Add Member");
        System.out.println("3. Borrow Item");
        System.out.println("4. Return Item");
        System.out.println("5. List Catalog");
        System.out.println("6. Report");
        System.out.println("7. Exit");
        System.out.println("8. Search Item by Title (Bonus)");
        System.out.println("9. Show Available Items (Bonus)");
    }

    private static void addItem() {
        System.out.println("Choose item type: 1. Book  2. Magazine  3. DVD");
        int type = readInt("Item type: ");
        String title = readText("Title: ");

        LibraryItem item;

        switch (type) {
            case 1:
                String author = readText("Author: ");
                int pages = readInt("Pages: ");
                item = new Book(title, author, pages);
                break;
            case 2:
                int issueNumber = readInt("Issue number: ");
                item = new Magazine(title, issueNumber);
                break;
            case 3:
                int runtime = readInt("Runtime in minutes: ");
                item = new DVD(title, runtime);
                break;
            default:
                System.out.println("Invalid item type.");
                return;
        }

        library.addItem(item);
    }

    private static void addMember() {
        String memberId = readText("Member ID: ");
        String name = readText("Member name: ");
        int maxAllowed = readInt("Maximum items allowed: ");

        Member member = new Member(memberId, name, maxAllowed);
        library.addMember(member);
    }

    private static void borrowItem() {
        String memberId = readText("Member ID: ");
        String itemId = readText("Item ID: ");

        try {
            library.borrowItem(memberId, itemId);
        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    private static void returnItem() {
        String memberId = readText("Member ID: ");
        String itemId = readText("Item ID: ");

        try {
            library.returnItem(memberId, itemId);
        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }

    private static void searchItem() {
        String title = readText("Enter item title: ");
        library.searchItemByTitle(title);
    }

    private static String readText(String message) {
        System.out.print(message);
        return input.nextLine();
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine();

            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
