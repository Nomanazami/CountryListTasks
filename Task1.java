// print country name find by user input

import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) {

        String[] Countries = {"USA", "Canada", "Mexico", "Brazil", "Argentina"};
        Scanner inp = new Scanner(System.in);

        System.out.print("Enter a country name: ");
        String countryName = inp.nextLine();

        boolean found = false;

        for (int i = 0; i < Countries.length; i++) {

            if (Countries[i].equalsIgnoreCase(countryName)) {
                found = true;
                break;   // match mil gaya to loop stop
            }
        }

        if (found) {
            System.out.println("Country found: " + countryName);
        } else {
            System.out.println("Country not found: " + countryName);
        }
    }
}