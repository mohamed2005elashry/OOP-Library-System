package library;

public abstract class LibraryItem {
    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

    private final String id;
    private String title;
    private boolean borrowed;

    protected LibraryItem(String title) {
        validateTitle(title);
        this.id = "ITEM-" + nextNumber++;
        this.title = title.trim();
        this.borrowed = false;
        totalItemsCreated++;
    }

    private void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        validateTitle(title);
        this.title = title.trim();
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void markBorrowed() {
        this.borrowed = true;
    }

    public void markReturned() {
        this.borrowed = false;
    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    public abstract int getLoanPeriodDays();

    public abstract String getType();

    public void displayInfo() {
        System.out.println(
                getId() + " | " +
                        getTitle() + " | " +
                        getType() + " | loan: " +
                        getLoanPeriodDays() + " days | " +
                        (isBorrowed() ? "OUT" : "available")
        );
    }
}