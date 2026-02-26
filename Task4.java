// print Last country name in alphaetical order

import java.util.Scanner;
import java.util.Arrays;

public class Task4 {

    public static void main(String[] args) {

        String[] Countries = {"USA", "Canada", "Mexico", "Brazil","Pakistan", "Argentina",};
        Arrays.sort(Countries);

        System.out.println("Last country alphabetically: " + Countries[Countries.length-1]);

       
    }
}