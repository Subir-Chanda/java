import java.util.*;

public class next_permutation {
    public static void main(String[] args) {
        int nums[] = { 1, 6, 5, 4, 3,2 };
        // 1,3,2,4,5,6
        // 1,5,2,3,4
        for (int i = nums.length - 1; i > 0; i--) {
            if (nums[i] > nums[i - 1]) {
                // swap
                int temp;
                temp = nums[i];
                nums[i] = nums[i - 1];
                nums[i - 1] = temp;
            } else {
                while (nums[i] < nums[i - 1]) {

                    i--;
                    if (i == 0) {
                        break;
                    }
                }
                if (i != 0 && i!=1) {

                    // swap

                    int temp;
                    temp = nums[nums.length - 1];
                    nums[nums.length - 1] = nums[i - 1];
                    nums[i - 1] = temp;

                    int te;
                    te = nums[i];
                    nums[i] = nums[nums.length - 1];
                    nums[nums.length - 1] = te;

                    for (int j = i + 1; j < nums.length - 2; j++) {
                        // swap
                        int tempp;
                        tempp = nums[j];
                        nums[j] = nums[j + 1];
                        nums[j + 1] = tempp;

                    }
                    break;
                } 
                else if(i==0) {
                    Arrays.sort(nums);
                }
                else{
                    

                }
            }
            break;
        }
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }

}
