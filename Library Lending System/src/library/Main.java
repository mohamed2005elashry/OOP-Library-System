package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = readInt(scanner, "Enter choice: ");

            switch (choice) {
                case 1 -> handleAddItem(library, scanner);
                case 2 -> handleAddMember(library, scanner);
                case 3 -> handleBorrowItem(library, scanner);
                case 4 -> handleReturnItem(library, scanner);
                case 5 -> library.listCatalog();
                case 6 -> library.printReport();
                case 7 -> {
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    return;
                }
                case 8 -> {
                    System.out.print("Enter title keyword: ");
                    String query = scanner.nextLine();
                    library.searchByTitle(query);
                }
                case 9 -> library.listAvailableItems();
                default -> System.out.println("Invalid choice. Please enter a number from 1 to 9.");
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
        System.out.println("9. Show Available Items Only (Bonus)");
    }

    private static void handleAddItem(Library library, Scanner scanner) {
        System.out.print("Kind (Book / Magazine / DVD): ");
        String kind = scanner.nextLine().trim();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        try {
            LibraryItem item;
            switch (kind.toLowerCase()) {
                case "book" -> {
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    int pages = readInt(scanner, "Pages: ");
                    item = new Book(title, author, pages);
                }
                case "magazine" -> {
                    int issueNumber = readInt(scanner, "Issue number: ");
                    item = new Magazine(title, issueNumber);
                }
                case "dvd" -> {
                    int runtime = readInt(scanner, "Runtime (minutes): ");
                    item = new DVD(title, runtime);
                }
                default -> {
                    System.out.println("Unknown item kind: " + kind);
                    return;
                }
            }
            library.addItem(item);
            System.out.println("Added " + item.getId() + " (" + item.getType() + ").");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add item: " + e.getMessage());
        }
    }

    private static void handleAddMember(Library library, Scanner scanner) {
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        int maxAllowed = readInt(scanner, "Max allowed items: ");

        try {
            Member member = new Member(memberId, name, maxAllowed);
            library.addMember(member);
            System.out.println("Added member " + member.getMemberId() + ".");
        } catch (IllegalArgumentException | LibraryException e) {
            System.out.println("Could not add member: " + e.getMessage());
        }
    }

    private static void handleBorrowItem(Library library, Scanner scanner) {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Item id: ");
        String itemId = scanner.nextLine().trim();

        try {
            library.borrowItem(memberId, itemId);
        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    private static void handleReturnItem(Library library, Scanner scanner) {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Item id: ");
        String itemId = scanner.nextLine().trim();

        try {
            library.returnItem(memberId, itemId);
        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}
