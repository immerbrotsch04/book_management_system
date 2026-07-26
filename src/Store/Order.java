package Store;
import Store.ListPack.ArrayListADT;
import Store.ListPack.LinkedStackADT;

public class Order{
    private static int orderid = 0;
    private int id;
    private String name;
    private String address;
    private String phone_number;
    private ArrayListADT<BookStore> book_list;
    private ArrayListADT<Integer> quantity_list;
    private String status;

    public Order(String name, String address, String phone_num)
    {
        this.id = ++orderid; // Increment order ID for each new order
        this.name = name;
        this.address = address;
        this.phone_number = phone_num;
        this.book_list = null;
        this.quantity_list = null;
        this.status = "Pending";
    }
    public int getId() {
        return id;
    }
    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public String getPhoneNumber(){
        return phone_number;
    }

    public void setBookList(ArrayListADT<BookStore> book_list, ArrayListADT<Integer> quantity_list) {
        this.book_list = book_list;
        this.quantity_list = quantity_list;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    @Override
    public String toString(){
        // Returns a string representation of the order using StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(id);
        sb.append(";    Customer Name: ").append(name).append("\n");
        sb.append("Delivery Address: ").append(address);
        sb.append(";    Phone Number: ").append(phone_number).append("\n");
        sb.append("Number of book items: ").append(book_list.size());
        sb.append(";    Status: ").append(status).append("\n\n");
        return sb.toString();
    }
    public String toSearchResult(){
        // Returns a string representation of the order using StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(id);
        sb.append(";    Customer Name: ").append(name).append("\n");
        sb.append("Delivery Address: ").append(address);
        sb.append(";    Phone Number: ").append(phone_number).append("\n");
        sb.append("Order items:\n");
        for (int i = 0; i < book_list.size(); i++){
            sb.append(book_list.get(i).toString());
            sb.append("   Quantity: ");
            sb.append(quantity_list.get(i).toString());
            sb.append("\n");
        }
        sb.append(";    Status: ").append(status).append("\n\n");
        return sb.toString();
    }
}
