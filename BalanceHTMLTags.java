import java.util.Scanner;
import java.util.Stack;

public class BalanceHTMLTags {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String line = in.nextLine();
        in.close();

        Stack<String> stack = new Stack<>();
        boolean balanced = true;
        int i = 0;

        while (i < line.length()) {
            if (line.charAt(i) == '<') {
                int end = line.indexOf('>', i);
                if (end == -1) {
                    balanced = false;
                    break;
                }

                String tag = line.substring(i + 1, end).replace(" ", "").toLowerCase();

                if (tag.startsWith("/")) {
                    String name = tag.substring(1);
                    if (stack.isEmpty() || !stack.pop().equals(name)) {
                        balanced = false;
                        break;
                    }
                } else {
                    stack.push(tag);
                }
                i = end + 1;
            } else {
                i++;
            }
        }

        if (balanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
    }
}