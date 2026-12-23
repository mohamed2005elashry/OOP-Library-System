package library;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Library {
    private final Map<String, LibraryItem> catalog = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private final Set<String> borrowedIds = new HashSet<>();

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        catalog.put(item.getId(), item);
    }

    public void addMember(Member member) throws LibraryException {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (members.containsKey(member.getMemberId())) {
            throw new LibraryException("Member ID already exists: " + member.getMemberId());
        }
        members.put(member.getMemberId(), member);
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new LibraryException("Member not found: " + memberId);
        }

        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new LibraryException("Item not found: " + itemId);
        }

        if (item.isBorrowed() || borrowedIds.contains(itemId)) {
            throw new LibraryException("item " + itemId + " is already out.");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("Member " + memberId + " has reached the borrowing limit.");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
        System.out.println("Borrowed " + itemId + " to " + memberId + ".");
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new LibraryException("Member not found: " + memberId);
        }

        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new LibraryException("Item not found: " + itemId);
        }

        if (!member.hasBorrowedItem(item)) {
            throw new LibraryException("Member " + memberId + " did not borrow item " + itemId + ".");
        }

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemId);
        System.out.println("Returned " + itemId + " from " + memberId + ".");
    }

    public void listCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("Catalog is empty.");
            return;
        }
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    // Bonus (+5): Show available items only
    public void listAvailableItems() {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (!item.isBorrowed()) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available items.");
        }
    }

    // Bonus (+5): Search item by title
    public void searchByTitle(String query) {
        if (query == null || query.trim().isEmpty()) {
            System.out.println("Search query cannot be empty.");
            return;
        }
        String normalized = query.trim().toLowerCase();
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (item.getTitle().toLowerCase().contains(normalized)) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No items matching: " + query);
        }
    }

    // Bonus (+5): Statistics by item type in the report
    public void printReport() {
        Map<String, Integer> countByType = new LinkedHashMap<>();
        for (LibraryItem item : catalog.values()) {
            String type = item.getType();
            countByType.put(type, countByType.getOrDefault(type, 0) + 1);
        }

        System.out.println("REPORT");
        System.out.println("Total items     : " + catalog.size());
        System.out.println("Currently out   : " + borrowedIds.size());
        System.out.println("Borrowed ids    : " + borrowedIds);
        System.out.println("Items by type   : " + countByType);
        System.out.println("Total created   : " + LibraryItem.getTotalItemsCreated());
    }
}