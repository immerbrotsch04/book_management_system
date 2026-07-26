package Store.Algorithms;

import Store.ListPack.ArrayListADT;
import Store.Order;

public class BinarySearch {
    // Find by ID for ConcreteQueue
    public static Order findOrderById(ArrayListADT<Order> orders, int id) {
        // Convert ConcreteQueue to ArrayListADT for binary search
        int left = 0;
        int right = orders.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            Order order = orders.get(mid);
            if (order.getId() == id) {
                return order;
            } else if (order.getId() < id) {
                left = mid + 1; // Search in the right half
            } else {
                right = mid - 1; // Search in the left half
            }
        }
        return null; // Order not found
    }
}
