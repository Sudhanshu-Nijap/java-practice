
import java.util.HashMap;
import java.util.Map;

public class MajorityEle {
    public static void main(String[] args) {

        int[] nums = { 1, 3, 2, 5, 1, 3, 1, 5, 1 };

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency

        // for (int num : nums) {
        // map.put(num, map.getOrDefault(num, 0) + 1);
        // }

        // Count frequency
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }

        // Find majority element

        // for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        // if (entry.getValue() > nums.length / 3) {
        // System.out.println(entry.getKey());
        // }
        // }

        // Find majority element
        for (int key : map.keySet()) {
            if (map.get(key) > nums.length / 3) {
                System.out.println(key);
            }
        }
    }
}
