// print country name and position find by user input  and swapping method

import java.util.Scanner;
import java.io.*;

public class Task2 {

public static void main(String[] args) {

    String[] Countries = {"USA", "Canada", "Mexico", "Brazil", "Argentina"};
    Scanner inp = new Scanner(System.in);
    System.out.print("Enter a country name: ");
    String countryName = inp.nextLine();

    boolean found = false;      //start my loop false rakha

    int position = -1;      //default (0,1,2,3,4) to hy start hy -1 dia

    for (int i=0 ; i < Countries.length; i++){
        if(Countries[i].equalsIgnoreCase(countryName)){

            found = true;
            position = i;   
            break;
        }
    }

        if(found){
              System.out.print(countryName + " is found at position : " + position);
        }else{
         System.out.print("Country Not Found :" + countryName);  
        }
     }
    }

// find and swapping  Country name

import java.util.Scanner;
import java.util.Arrays;

public class Task8 {

    public static void main(String[] args) {

        String[] Countries = {"USA", "Canada", "Mexico", "Brazil", "Pakistan", "Argentina"};

        // Step 1: Sort alphabetically
        Arrays.sort(Countries);

        System.out.println("Countries in Alphabetical Order:");
        for (int i = 0; i < Countries.length; i++) {
            System.out.println(i + " → " + Countries[i]);
        }

        Scanner inp = new Scanner(System.in);

        // Step 2: Take country name
        System.out.print("\nEnter country name to move: ");
        String name = inp.nextLine();

        // Step 3: Find index of that country
        int sourceIndex = -1;

        for (int i = 0; i < Countries.length; i++) {
            if (Countries[i].equalsIgnoreCase(name)) {
                sourceIndex = i;
                break;
            }
        }

        if (sourceIndex == -1) {
            System.out.println("Country not found!");
            return;
        }

        // Step 4: Take target index
        System.out.print("Enter target index: ");
        int targetIndex = inp.nextInt();

        // Step 5: Swap using temp
        String temp = Countries[sourceIndex];
        Countries[sourceIndex] = Countries[targetIndex];
        Countries[targetIndex] = temp;

        // Step 6: Print updated array
        System.out.println("\nUpdated Countries List:");
        for (int i = 0; i < Countries.length; i++) {
            System.out.println(i + " → " + Countries[i]);
        }
    }
}
