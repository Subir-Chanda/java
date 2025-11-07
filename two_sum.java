import java.util.HashMap;

public class two_sum {
    public int[] find_towSum(int nums[], int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans[] = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                ans[0] = i;
                ans[1] = map.get(target - nums[i]);
                break;
            } else {
                map.put(nums[i], i);

            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = { 1, 3, 5, 7, 2, 9 };
        int target = 9;
        two_sum sol = new two_sum();
        System.out.print(sol.find_towSum(nums, target)[0] + " " + sol.find_towSum(nums, target)[1]);

    }

}
