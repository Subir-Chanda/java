public class peak_index_in_mountain_array {
    public int find_peak(int arr[]) {
        int low = 0;
        int high = arr.length - 1;
        while (high >= low) {
            if (high < 2) {
                return 0;
            }
            int mid = (low + high) / 2;
            if ((arr[mid] > arr[mid + 1]) && (arr[mid] > arr[mid - 1])) {
                return mid;
            } else if ((arr[mid] < arr[mid + 1]) && (arr[mid] > arr[mid - 1])) {
                low = mid;
            } else if ((arr[mid] > arr[mid + 1]) && (arr[mid] < arr[mid - 1])) {
                high = mid;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 3, 3, 3, 5, 2, 2 };
        // 1, 2, 3, 3, 3, 3, 5, 2, 2 this imput is not for this question,
        // but we have to make valid for this imput too.

        peak_index_in_mountain_array sol = new peak_index_in_mountain_array();
        int k = sol.find_peak(arr);
        System.out.println(k);
    }

}
