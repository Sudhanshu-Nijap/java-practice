import java.util.*;

public class Hahmap {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<String, Integer>();

        // add
        hm.put("India", 100);
        hm.put("Australia", 200);
        hm.put("USA", 50);
        System.out.println(hm);

        hm.put("USA", 500000);
        System.out.print(hm);

        // search
        // map.containsKey("USA")
    }
}
