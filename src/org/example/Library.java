package org.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {
    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    public Library() {
        catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        if (catalog.containsKey(item.getId())) {
            throw new IllegalArgumentException("This item ID already exists.");
        }
        catalog.put(item.getId(), item);
        System.out.println("Item added successfully. ID: " + item.getId());
    }

    public void addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException("Member ID already exists.");
        }
        members.put(member.getMemberId(), member);
        System.out.println("Member added successfully.");
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member " + memberId + " does not exist.");
        }
        if (item == null) {
            throw new LibraryException("Item " + itemId + " does not exist.");
        }
        if (item.isBorrowed() || borrowedIds.contains(itemId)) {
            throw new LibraryException("Item " + itemId + " is already out.");
        }
        if (!member.canBorrowMore()) {
            throw new LibraryException("Member has reached the borrowing limit.");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
        System.out.println("Borrowed " + itemId + " to " + memberId + ".");
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member " + memberId + " does not exist.");
        }
        if (item == null) {
            throw new LibraryException("Item " + itemId + " does not exist.");
        }
        if (!member.hasBorrowedItem(item)) {
            throw new LibraryException("This member did not borrow item " + itemId + ".");
        }

        member.removeBorrowedItem(item);
        item.markReturned();
        borrowedIds.remove(itemId);
        System.out.println("Returned " + itemId + " from " + memberId + ".");
    }

    public void listCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("The catalog is empty.");
            return;
        }
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    public void listAvailableItems() {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (!item.isBorrowed()) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("There are no available items.");
        }
    }

    public void searchItemByTitle(String title) {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (item.getTitle().equalsIgnoreCase(title.trim())) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No item found with that title.");
        }
    }

    public void printReport() {
        Map<String, Integer> countsByType = new HashMap<>();

        for (LibraryItem item : catalog.values()) {
            String type = item.getType();
            countsByType.put(type, countsByType.getOrDefault(type, 0) + 1);
        }

        System.out.println("---------- REPORT ----------");
        System.out.println("Total items     : " + catalog.size());
        System.out.println("Currently out   : " + borrowedIds.size());
        System.out.println("Borrowed ids    : " + borrowedIds);
        System.out.println("Items by type   : " + countsByType);
        System.out.println("Total created   : " + LibraryItem.getTotalItemsCreated());
        System.out.println("----------------------------");
    }
}
