import java.util.Scanner;

public class stiring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String s2 = sc.nextLine();

        int k = s.compareTo(s2);
        System.out.println(k);
        // if s>s2 then return +ve
        // if s==s2 then return 0
        // if s<s2 then retrun -ve
        sc.close();
    }

}
