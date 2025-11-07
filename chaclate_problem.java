import java.util.ArrayList;

import java.util.Collections;

public class chaclate_problem {
    public static void main(String[] args) {
        // int arr[] = { 1, 2, 3, 4, 5, 6, 6 };
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        arr.add(6);
        Collections.sort(arr);

        int m = 3;
        int sum = Integer.MAX_VALUE;
        for (int i = 0; i < arr.size() - m; i++) {
            if ((arr.get(m + i) - arr.get(i)) < sum) {
                sum = arr.get(m + i) - arr.get(i);

            }

        }
        System.out.println(sum);
        // System.out.println(sum);
    }

}
