public class Task4 {
    public static void main(String[] args) {
        String input = "civic";

        StringBuilder sb = new StringBuilder(input);
        String reversed = sb.reverse().toString();
        
        System.out.println(reversed);

        if (input.equals(reversed)) {
            System.out.println("The input string is a palindrome.");
        } else {
            System.out.println("The input string is not a palindrome.");
        }
    }
}