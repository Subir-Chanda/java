import java.util.*;

public class Solution {
    public void reverseArray(int arr[], int newarr[]) {
        // code here

        for (int i = 0; i < arr.length; i++) {
            newarr[i] = arr[arr.length - 1 - i];

        }

    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6 };
        int n = arr.length;
        int newarr[] = new int[n];
        Solution sol = new Solution();
        sol.reverseArray(arr, newarr);
        arr = newarr;
        System.out.println(Arrays.toString(arr));
    }
}