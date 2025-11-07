// we cant not manupulate string in java thats way we use string builder
public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("subir");
        System.out.println(sb);
        System.out.println(sb.charAt(0));
        // changing a character in the begining
        sb.setCharAt(0, 'a');
        System.out.println(sb);
        // inserting new character in the begining
        sb.insert(0, "p");
        System.out.println(sb);
        // we can insert a string also
        sb.insert(0, "pull");
        System.out.println(sb);
        // deleting a sub string from a string
        sb.delete(0, 4);
        System.out.println(sb);
        // append new string at end of string
        sb.append(" how are you?");
        System.out.println(sb);
        // appending a string
        sb.append(10);
        System.out.println(sb);

    }

}
