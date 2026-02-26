// print 1st country name and order  in alphaetical order

import java.util.Scanner;
import java.util.Arrays;

public class Task5 {

    public static void main(String[] args) {
        String[] Countries = {"USA", "Canada", "Mexico", "Brazil","Pakistan", "Argentina",};

        Arrays.sort(Countries);
        String firstCountry = Countries[0]; //Argentenia

        int position = 0;           // 0-based index
        int humanPosition = position + 1;  // 1-based
    
       System.out.println("First country alphabetically: " + firstCountry + ", Position: " + humanPosition);
       
    }
}