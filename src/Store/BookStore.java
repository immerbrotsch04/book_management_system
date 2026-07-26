package Store;

public class BookStore {
    private String bookid;
    private String title;
    private String author;
    private int itemQty;

    public BookStore(String id, String title, String author, int i_qty) {
        this.bookid = id;
        this.title = title;
        this.author = author;
        setItemQty(i_qty);
    }

    public String getBookId() {
        return this.bookid;
    }
    public String getTitle(){
        return this.title;
    }
    public String getAuthor() {
        return this.author;
    }
    public Integer getItemQty() {
        return this.itemQty;
    }
    public void setItemQty(int i_Qty) {
        if (i_Qty >= 0) {
            this.itemQty = i_Qty;
        } else {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
    }
    // Check if the book is out of stock
    public boolean isAvailable() {
        return this.itemQty >= 0;
    }
    // Reduce the quantity of book when order is made
    public void reduceQty(int amount) {
        this.itemQty -= amount;
    }

    @Override
    public String toString() {
        return String.format("Book ID: %s   Title: %s\nAuthor: %s",
                bookid, title, author, itemQty);
    }
}
