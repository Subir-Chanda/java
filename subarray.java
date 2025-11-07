public class subarray {
    public static void main(String[] args) {
        int arr[] = { 5, 4, -1, 7, 8 };
        int sum = 0;
        int recent = 0;
        int k = 0;
        while (k != 6) {

            for (int i = k; i < arr.length; i++) {
                for (int j = k; j <= i; j++) {
                    recent += arr[j];
                    System.out.print(recent + " ");
                }
                if (recent > sum) {
                    sum = recent;
                }
                recent = 0;
                System.out.print(" ");
            }
            System.out.println();
            k++;
        }
        int a = Integer.MIN_VALUE;
        System.out.println(a);
        System.out.println(sum);
    }

}
