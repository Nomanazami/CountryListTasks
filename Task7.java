import java.util.Scanner;
import java.util.Arrays;

public class Task7 {

    public static void main(String[] args) {

        String[] Countries = {"USA", "Canada", "Mexico", "Brazil", "Pakistan", "Argentina"};

        // Step 1: Sort Alphabetically
        Arrays.sort(Countries);

        System.out.println("Countries in Alphabetical Order:");
        for (int i = 0; i < Countries.length; i++) {
            System.out.println(i + " → " + Countries[i]);
        }

        Scanner inp = new Scanner(System.in);

        // Step 2: Take source and target index
        System.out.print("Enter source index (country to move): ");
        int source = inp.nextInt();

        System.out.print("Enter target index (where to move): ");
        int target = inp.nextInt();

        // Step 3: Swap using temp
        String temp = Countries[source];
        Countries[source] = Countries[target];
        Countries[target] = temp;

        // Step 4: Print updated array
        System.out.println("\nUpdated Countries List:");
        for (int i = 0; i < Countries.length; i++) {
            System.out.println(i + " → " + Countries[i]);
        }
    }
}