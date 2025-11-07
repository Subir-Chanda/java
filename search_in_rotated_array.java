public class search_in_rotated_array {

    public int search(int nums[], int target) {
        int low = 0;
        int high = nums.length - 1;
        while (high >= low) {
            int mid = (low + high) / 2;

            if (nums[mid] == target) {
                return 1;

            } else if ((nums[mid] > nums[low])) {
                if ((target >= nums[low] && target < nums[mid])) {

                    high = mid - 1;
                } else {
                    low = mid + 1;

                }
            } else if ((nums[mid] < nums[low])) {
                if ((target > nums[mid] && target <= nums[high])) {

                    low = mid + 1;
                } else {

                    high = mid - 1;
                }
            } else if (nums[mid] == nums[low]) {
                if (low + 1 < nums.length) {
                    low = low + 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int nums[] = { 1, 5, 3 };
        // 8,9,1,2,3,4,5,6,7
        int target = 0;
        search_in_rotated_array sol = new search_in_rotated_array();
        int a = sol.search(nums, target);
        System.out.println(a);
    }

}
