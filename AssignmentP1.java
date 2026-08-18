import java.util.Scanner;

public class AssignmentP1 {

    public static String processText(String input) {
        String result = input.trim();
        result = result.strip();
        if (result.isEmpty()) {
            return "EMPTY STRING";
        }
        if (result.equals("admin")) {
            return "RESERVED WORD";
        }
        if (result.equalsIgnoreCase("admin")) {
            return "RESERVED WORD";
        }
        result = result.replace("_", " ");
        String lowerCaseResult = result.toLowerCase();
        if (lowerCaseResult.startsWith("temp")
                && lowerCaseResult.endsWith("user")) {
            result = result.concat("_FLAGGED");
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String output = processText(input);

        System.out.println("Output: " + output);

        sc.close();
    }
}