// print 1st   country name in alphaetical order

import java.util.Scanner;
import java.util.Arrays;

public class Task3 {

    public static void main(String[] args) {

        String[] Countries = {"USA", "Canada", "Mexico", "Brazil","Pakistan", "Argentina",};
        Arrays.sort(Countries);

        System.out.println("First country alphabetically: " + Countries[0]);

       
    }
}