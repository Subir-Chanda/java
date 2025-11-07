public class sort_color_best_approch {
    public void sort_array(int arr[]) {
        int low = 0, mid = 0, high = arr.length - 1;
        while (mid <= high) {

            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                mid++;
                low++;

            }
            if (arr[mid] == 1) {
                mid++;

            }
            if (mid <= high) {

                if (arr[mid] == 2) {
                    int temp = arr[mid];
                    arr[mid] = arr[high];
                    arr[high] = temp;
                    high--;

                }
            }
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 0, 1, 2, 0, 1, 1, 0 };
        sort_color_best_approch sol = new sort_color_best_approch();
        sol.sort_array(arr);

    }

}
