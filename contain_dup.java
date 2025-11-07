import java.util.HashSet;

public class contain_dup {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4 };
        HashSet<Integer> ser = new HashSet<>();
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            if (ser.contains(arr[i])) {
                cnt = -1;
                break;
            } else {
                ser.add(arr[i]);
            }

        }
        if (cnt == -1) {
            System.out.println("has element");

        } else {

            System.out.println("no duplicate");
        }

    }

}
