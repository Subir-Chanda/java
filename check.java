public class check {
    public static void main(String[] args) {
        StringBuilder a = new StringBuilder("Marge, let's \\\"[went].\\\" I await {news} telegram.");
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < a.length(); i++) {

            int b = a.charAt(i);
            if ((b >= 65 && b <= 91) || (b >= 97 && b <= 123) || (b >= 48 && b < 58)) {
                if (b >= 65 && b <= 91) {
                    b += 32;
                    char c = (char) b;
                    a.setCharAt(i, c);
                }
                s.append(a.charAt(i));

            }

        }
        System.out.println(s);

        for (int i = 0; i <= s.length() / 2 - 1; i++) {
            if (s.charAt(i) != s.charAt(s.length() - (i + 1))) {
                System.out.println("false");
                break;
            }

        }
        System.out.println("ture");
    }

}
