import java.util.*;

public class Arraylist {
    public static void main(String[] args) {
        // Integer | Float | String | Boolean

        ArrayList<Integer> list = new ArrayList<Integer>();
        ArrayList<String> strList = new ArrayList<String>();

        // to add from end
        list.add(20);
        list.add(90);
        list.add(30);
        list.add(15);
        list.add(40);

        // to add any index
        list.add(0, 10);

        System.out.println(list);

        // to get ele by index
        int getEle = list.get(3);
        // to set / update ele by index
        list.set(0, 5);
        // to remove by index
        int removeEle = list.remove(3);

        System.out.println(getEle);
        System.out.println(removeEle);
        // size (length)
        System.out.println(list.size());
        System.out.println(list);

        Collections.sort(list);
        System.out.println(list);

        strList.add("add");
        strList.add("sub");
        System.out.println(strList);
    }
}
