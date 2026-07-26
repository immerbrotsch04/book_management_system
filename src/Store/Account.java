package Store;

import Store.ListPack.ArrayListADT;
import Store.ListPack.LinkedStackADT;

public class Account{
    private String id;
    private ArrayListADT<Order> orderlist;
    private LinkedStackADT<Order> completedList;

    public Account(String idname){
        this.id = idname;
        this.orderlist = new ArrayListADT<Order>();
        this.completedList = new LinkedStackADT<Order>();
    }
    public String getname() {
        return id;
    }
    public Order seeFirstOrder(){
        if (orderlist.isEmpty()) {
            throw new IllegalStateException("No orders available.");
        }
        return orderlist.get(0); // Assuming ArrayListADT has a get method
    }
    public ArrayListADT<Order> getOrderList() {
        return orderlist;
    }
    public LinkedStackADT<Order> getCompletedList() {
        return completedList;
    }
    public String showAll(){
        if (orderlist.isEmpty()) {
            return "No pending orders recently.";
        } else {
            return orderlist.toString();
        }
    }
    public String showAllCompleted(){
        if (completedList.isEmpty()) {
            return "No completed orders.";
        } else {
            return completedList.toString();
        }
    }
    public void addOrder(Order o){
        orderlist.add(o);
    }
    public void shiftToCompleted(){
        // Move the first order from orderlist to completedList
        if (!orderlist.isEmpty()) {
            Order completedOrder = orderlist.remove(0);
            completedList.push(completedOrder);
            completedOrder.setStatus("Completed");
        } else {
            throw new IllegalStateException("No orders to complete.");
        }
    }
}
