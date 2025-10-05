import java.util.Scanner;

public class Flames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String name1 = sc.nextLine().toLowerCase().replaceAll("\\s+", "");

        System.out.print("Enter second name: ");
        String name2 = sc.nextLine().toLowerCase().replaceAll("\\s+", "");

        // Remove common letters
        StringBuilder n1 = new StringBuilder(name1);
        StringBuilder n2 = new StringBuilder(name2);

        for (int i = 0; i < n1.length(); i++) {
            char ch = n1.charAt(i);
            int index = n2.indexOf(String.valueOf(ch));
            if (index != -1) {
                n1.deleteCharAt(i);
                n2.deleteCharAt(index);
                i--; // adjust index after deletion
            }
        }

        int count = n1.length() + n2.length();

        // FLAMES logic
        String flames = "FLAMES";
        StringBuilder result = new StringBuilder(flames);

        int index = 0;
        while (result.length() > 1) {
            index = (index + count - 1) % result.length();
            result.deleteCharAt(index);
        }

        char finalChar = result.charAt(0);
        String relation = "";

        switch (finalChar) {
            case 'F':
                relation = "Friends";
                break;
            case 'L':
                relation = "Lovers";
                break;
            case 'A':
                relation = "Affection";
                break;
            case 'M':
                relation = "Marriage";
                break;
            case 'E':
                relation = "Enemies";
                break;
            case 'S':
                relation = "Siblings";
                break;
        }

        System.out.println("\nRelationship Status: " + relation);
        sc.close();
    }
}
