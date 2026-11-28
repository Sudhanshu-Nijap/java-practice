import java.util.*;

public class Hashset {
    // insert, search/contains , remove - O(1)
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<Integer>();
        // add value
        hs.add(10);
        hs.add(20);
        hs.add(10);

        hs.add(30);
        hs.add(70);
        hs.add(180);

        System.out.println(hs);

        // search value
        if (hs.contains(20)) {
            System.out.println("Contains 20");
        } else {
            System.out.println("Does not Contains 20");
        }
        // remove by value
        hs.remove(10);
        System.out.println(hs);

        System.out.println(hs.size());

        // iterator
        Iterator it = hs.iterator();

        // hasNext() , next () ,

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}