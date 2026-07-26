package Store;
import Store.ListPack.*;
import Store.Algorithms.*;
import java.util.Scanner;

public class BookStoreOnline {
    static ArrayListADT<Account> accl = new ArrayListADT<>();
    static ConcreteQueue<Order> orders = new ConcreteQueue<Order>();
    static ArrayListADT<BookStore> bookItems = new ArrayListADT<BookStore>();
    static Scanner sc = new Scanner(System.in);
    static Account acc_d = null;

    public static void main(String[] args) {

        accl.add(new Account("John"));
        accl.add(new Account("Vanessa"));
        accl.add(new Account("Matt"));

        bookItems.add(new BookStore("FTSL0001", "Harry Potter and the Sorcerer's Stone", "J.K.Rowling", 10));
        bookItems.add(new BookStore("DETL0012", "File No. 113", "Emile Gaboriau", 12));
        bookItems.add(new BookStore("FTSL0003", "The Story of a Seagull and the Cat Who Taught Her to Fly", "Luis Sepulveda", 15));
        bookItems.add(new BookStore("DETL0017", "Sherlock Holmes - A Study in Scarlet", "Arthur Conan Dolye", 8));
        bookItems.add(new BookStore("SOL0005", "The Adventure of Tom Saywer", "Mark Twain", 14));
        bookItems.add(new BookStore("DETL0014", "The Hound of the Baskervilles", "Arthur Conan Dolye", 14));

        boolean run = true;
        while (run) {
            System.out.println("----------");
            System.out.println("Select mode to access the programme:");
            System.out.println("1. Customer.");
            System.out.println("2. Administrator.");
            System.out.println("3. Close programme.");
            System.out.print("Your choice: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    boolean c_o = true;
                    while (c_o) {
                        System.out.println("$--///BookStore Online///--$");
                        System.out.println("Welcome to the store!");
                        System.out.println("Choose an option: ");
                        System.out.println("1. Change Account.");
                        System.out.println("2. View All Accounts.");
                        System.out.println("3. Create New Order.");
                        System.out.println("4. Orders History.");
                        System.out.println("5. Search Order.");
                        System.out.println("6. Book Library.");
                        System.out.println("7. Exit");
                        System.out.print("Your choice: ");
                        String m = sc.nextLine();
                        switch (m) {
                            case "1":
                                AccChange();
                                break;
                            case "2":
                                DisplayAccounts();
                                break;
                            case "3":
                                try {
                                    if (acc_d == null) {
                                        System.out.println("No account selected. Please select an account first.");
                                    } else {
                                        MakeOrder();
                                    }
                                } catch (Exception e) {
                                    System.out.println("Error creating order: " + e.getMessage());
                                }
                                break;
                            case "4":
                                if (acc_d == null) {
                                    System.out.println("No account selected. Please select an account first.");
                                } else {
                                    orderHistory();
                                }
                                break;
                            case "5":
                                if (acc_d == null) {
                                    System.out.println("No account selected. Please select an account first.");
                                } else {
                                    searchOrder();
                                }
                                break;
                            case "6":
                                Library();
                                break;
                            case "7":
                                c_o = false;
                                break;
                            default:
                                System.out.print("Invalid choice. Try again.");
                                break;
                        }
                    }
                    break;
                case "2":
                    System.out.print("Type password for administrator: ");
                    String pass = sc.nextLine();
                    if (!pass.equals("555555")) {
                        System.out.println("Wrong password. Access denied.");
                        break;
                    }
                    boolean a_o = true;
                    while (a_o) {
                        System.out.println("--///BookStore *Administrator* ///--");
                        System.out.println("Hello, admin!");
                        System.out.println("Choose an option: ");
                        System.out.println("1. Check Newest Orders.");
                        System.out.println("2. View Library.");
                        System.out.println("3. New Books.");
                        System.out.println("4. Complete Orders.");
                        System.out.println("5. Check Completed Orders.");
                        System.out.println("6. Exit.");
                        System.out.print("Your choice: ");
                        String a = sc.nextLine();
                        switch (a) {
                            case "1":
                                if (orders.isEmpty()) {
                                    System.out.println("No new orders available.");
                                } else {
                                    System.out.println("Newest Orders:");
                                    System.out.println(orders.toString());
                                }
                                break;
                            case "2":
                                Library();
                                break;
                            case "3":
                                addBook();
                                break;
                            case "4":
                                completeOrder();
                                break;
                            case "5":
                                completedOrderlist();
                            case "6":
                                a_o = false;
                                break;
                            default:
                                System.out.println("Invalid choice. Try again.");
                                break;

                        }
                    }
                    break;
                case "3":
                    System.out.print("Programme closing...");
                    run = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
                    break;
            }
        }
        sc.close();
    }
    static void AccChange () {    // Change account
        System.out.print("Please type your account's number in the list (1-" + accl.size() + "): ");
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("No account chosen. Try again!");
        } else {
            int i = Integer.parseInt(input) - 1;
            if (i >= 0 && i < accl.size()) {
                acc_d = accl.get(i);
                System.out.println("Account changed to: " + acc_d.getname());
            } else {
                System.out.println("Invalid account number. Try again!");
            }
        }
    }
    static void DisplayAccounts () {  // Display account list
        System.out.println("List of accounts:");
        for (int i = 0; i < accl.size(); i++) {
            System.out.print((i + 1) + ". ");
            System.out.println(accl.get(i).getname());
        }
    }
    static void MakeOrder () {    // Create new order
        String name = acc_d.getname();
        System.out.print("Please type your delivery address: ");
        String address = sc.nextLine();
        System.out.print("Please type your phone number: ");
        String phone = sc.nextLine();
        ArrayListADT<BookStore> addlist = new ArrayListADT<BookStore>();
        ArrayListADT<Integer> qtylist = new ArrayListADT<>();
        boolean addrun = true;
        while (addrun) {
            System.out.println("Type in information of the ordered book (Type '#e' and press Enter to completed order): ");
            System.out.print("Book ID: ");
            String bookId = sc.nextLine();
            System.out.print("Ordered quantity: ");
            String qty = sc.nextLine();
            if (bookId.isEmpty() || qty.isEmpty()) {
                System.out.println("Input for order must not empty. Try again!");
            } else if (bookId.equals("#e") || qty.equals("#e")) {
                if (addlist.isEmpty()) {
                    System.out.println("No books added to the order. Order not created.");
                } else {
                    Order newO = new Order(name, address, phone);
                    if (addlist.size() > 1) {
                        boolean arrange = true;
                        while (arrange) {
                            System.out.println("What kind of sorting do you want to apply to the list:");
                            System.out.println("1. Sort by book title.");
                            System.out.println("2. Sort by author name.");
                            System.out.print("Your choice: ");
                            String sortChoice = sc.nextLine();
                            switch (sortChoice) {
                                case "1":
                                    Insertionsort.run(addlist, qtylist);
                                    arrange = false;
                                    break;
                                case "2":
                                    Selectionsort.run(addlist, qtylist);
                                    arrange = false;
                                    break;
                                default:
                                    System.out.println("Invalid choice. No sorting applied.");
                                    break;
                            }
                        }
                    }
                    newO.setBookList(addlist, qtylist);
                    orders.enqueue(newO);
                    acc_d.addOrder(newO);
                    System.out.println("Order Details: " + newO.toString());
                    System.out.println("Order created successfully!");


                }
                addrun = false;
            } else {
                int quantity = Integer.parseInt(qty);
                BookStore book = null;
                for (int i = 0; i < bookItems.size(); i++) {
                    if (bookItems.get(i).getBookId().equals(bookId)) {
                        book = bookItems.get(i);
                        break;
                    }
                }
                if (book != null && book.isAvailable() && quantity <= book.getItemQty() && quantity > 0) {
                    book.reduceQty(quantity);
                    addlist.add(book);
                    qtylist.add(quantity);
                    System.out.println("Book added to order: " + book.getTitle() + " - " + book.getAuthor() + " (Quantity: " + quantity + ")");
                } else {
                    System.out.println("Book not available or unavailable quantity number.");
                }
            }
        }
    }
    static void orderHistory () {     // Show account's order history
        System.out.println("Your Order History:");
        System.out.println("Pending:");
        System.out.println(acc_d.showAll());
        System.out.println("Completed Orders:");
        System.out.println(acc_d.showAllCompleted());
    }
    static void Library(){
        if (bookItems.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            System.out.println("Library List of Books:");
            for (int i = 0; i < bookItems.size(); i++) {
                System.out.println(bookItems.get(i).toString() + ";     In stock: " + bookItems.get(i).getItemQty());
            }
        }
    }
    static void searchOrder () {    // Search order by id
        System.out.print("Enter the order ID: ");
        String idsearch = sc.nextLine();
        boolean found = false;
        System.out.println("Search result: ");
        if (!idsearch.isEmpty()) {
            Order so = BinarySearch.findOrderById(acc_d.getOrderList(), Integer.parseInt(idsearch));
            if (so != null) {
                found = true;
                System.out.println("Order found: " + so.toSearchResult());
            } else {
                System.out.println("No orders found matching the search criteria.");
            }
        } else {
            System.out.println("No ID provided for search.");
        }
        if (!found) {
            System.out.println("No orders found matching the search criteria.");
        }
    }
    // Admin functions
    static void addBook() {
        System.out.println("Add new book to the library:");
        System.out.print("Book ID: ");
        String bookId = sc.nextLine();
        System.out.print("Book Title: ");
        String bookTitle = sc.nextLine();
        System.out.print("Book Author: ");
        String bookAuthor = sc.nextLine();
        System.out.print("Book Quantity: ");
        String bookQty = sc.nextLine();
        if (bookId.isEmpty() || bookTitle.isEmpty() || bookAuthor.isEmpty() || bookQty.isEmpty()) {
            System.out.println("All fields are required. Book not added.");
        } else {
            int quantity = Integer.parseInt(bookQty);
            if (quantity <= 0) {
                System.out.println("Invalid quantity. Book not added.");
            } else {
                BookStore newBook = new BookStore(bookId, bookTitle, bookAuthor, quantity);
                bookItems.add(newBook);
                System.out.println("Book added successfully!");
            }
        }
    }
    static void completeOrder(){
        if (orders.isEmpty()) {
            System.out.println("No orders to complete.");
            return;
        } else {
            // Complete the first order in the queue
            try {
                Order completed = orders.dequeue();
                String completedacc = completed.getName();
                for (int i = 0; i < accl.size(); i++) {
                    if (accl.get(i).getname().equals(completedacc)) {
                        accl.get(i).shiftToCompleted();
                        break;
                    }
                }
                System.out.println("Order completed: " + completed.toString());
            } catch (IllegalStateException e) {
                System.out.println("Error completing order: " + e.getMessage());
            }
        }
    }
    static void completedOrderlist(){
        DisplayAccounts();
        System.out.print("Please type account's number you want to see in the list (1-" + accl.size() + "): ");
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("No account chosen. Try again!");
        } else {
            int i = Integer.parseInt(input) - 1;
            if (i >= 0 && i < accl.size()) {
                Account coa = accl.get(i);
                System.out.println("Completed list of " + coa.getname());
                System.out.println(coa.getCompletedList().toString());
            } else {
                System.out.println("Invalid account number. Try again!");
            }
        }
    }
}