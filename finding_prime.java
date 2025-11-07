public class finding_prime {
    public static void main(String[] args) {
        for (int i = 0; i < 100; i++) {
            if ((i * i - 1) % 24 == 0) {
                System.out.print(i + " ");
            }
        }
    }

}
