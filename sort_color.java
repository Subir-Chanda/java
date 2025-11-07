public class sort_color {
    public void find_sort_color(int nums[]) {
        int newarr[] = new int[3];
        for (int i = 0; i < nums.length; i++) {
            newarr[nums[i]]++;
        }
        int count = 0;
        int k = 0;
        for (int i = 0; i < 3; i++) {

            while (count < newarr[i]) {
                nums[k] = i;
                count++;
                k++;
            }
            count = 0;
        }

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }

    }

    public static void main(String[] args) {
        int nums[] = { 2, 0, 2, 1, 1, 0, 1 };
        sort_color sol = new sort_color();
        sol.find_sort_color(nums);
    }

}
