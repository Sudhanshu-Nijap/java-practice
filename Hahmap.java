import java.util.*;

public class Hahmap {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<String, Integer>();

        // add
        hm.put("India", 100);
        hm.put("Australia", 200);
        hm.put("USA", 50);
        hm.put("Italy", 60);
        System.out.println(hm);

        // update key's value (if already exist)
        hm.put("USA", 500000);
        System.out.println(hm);

        // remove
        hm.remove("Italy");

        // search
        if (hm.containsKey("USA")) {
            System.out.println("USA present");
        } else {
            System.out.println("USA not present");
        }

        // key present
        System.out.println(hm.get("India")); // 100

        // key not present
        System.out.println(hm.get("China")); // null

        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        map.put(0, 10);
        map.put(1, 20);
        map.put(2, 30);
        map.put(3, 40);

        for (int i = 0; i < map.size(); i++) {
            System.out.println(map.get(i));
        }

        // loop Hashmap and display key and values
        // using Map.Entry
        for (Map.Entry<String, Integer> e : hm.entrySet()) {
            System.out.println(e.getKey()); // key
            System.out.println(e.getValue()); // value
        }

        // using Set
        Set<String> keys = hm.keySet();

        for (String k : keys) {
            System.out.println(k + " = " + hm.get(k));
        }

        // dispaly key and values
        System.out.println(map.keySet()); // displays key only
        System.out.println(map.values()); // displays values only
        System.out.println(map.entrySet()); // displays both key and values k=v

        // update value
        for (Map.Entry<String, Integer> entry : hm.entrySet()) {
            System.out.println(entry.getKey()); // key
            System.out.println(entry.getValue()); // value

            entry.setValue(entry.getValue() + 1); // increment value by 1
            System.out.println(entry.getValue());

        }

        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(1, 2);

        // removes all entry from hasahmap
        // mp.clear();

        System.out.println(mp.isEmpty());

    }
}
