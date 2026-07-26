package Store.Algorithms;
import Store.BookStore;
import Store.ListPack.ArrayListADT;

public class Insertionsort {
    public static void run(ArrayListADT<BookStore> array, ArrayListADT<Integer> qtylist) {
        for (int i = 1; i < array.size(); i++) {
            BookStore key = array.get(i);
            int j = i - 1;

            while (j >= 0 && array.get(j).getTitle().compareTo(key.getTitle()) > 0) {
                array.set(j + 1, array.get(j));
                qtylist.set(j + 1, qtylist.get(j));
                j = j - 1;
            }
            array.set(j + 1, key);
            qtylist.set(j + 1, qtylist.get(i));
        }
    }
}