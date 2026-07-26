package Store.Algorithms;

import Store.BookStore;
import Store.ListPack.ArrayListADT;

public class Selectionsort {
    public static void run(ArrayListADT<BookStore> list, ArrayListADT<Integer> qtylist) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (list.get(j).getAuthor().compareTo(list.get(minIndex).getAuthor()) < 0) {
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first element
            if (minIndex != i) {
                BookStore temp = list.get(i);
                list.set(i, list.get(minIndex));
                qtylist.set(i, qtylist.get(minIndex));
                list.set(minIndex, temp);
                qtylist.set(minIndex, qtylist.get(i));
            }
        }
    }
}
