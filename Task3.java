// print 1st   country name in alphaetical order

import java.util.Scanner;
import java.util.Arrays;

public class Task3 {

    public static void main(String[] args) {

        String[] Countries = {"USA", "Canada", "Mexico", "Brazil","Pakistan", "Argentina",};
        // Arrays.sort(Countries);         // we apply userdefine fn of sorting arr
        String temp;

        for(int i =0 ; i<Countries.length ; i++){  //i → current element
            for(int j= i+1; j < Countries.length ; j++){  //j → next elements


                if(Countries[i].compareTo(Countries[j]) > 0){ //left string bada hai

                    temp = Countries[i];
                    Countries[i] = Countries[j];
                    Countries[j] = temp;
                }

            }
        }
     for(int i =0 ; i< Countries.length ; i++){
        System.out.println("Countries in Alphabetical Order: " + Countries[i] + "");

     }
      System.out.println("\nFirst country alphabetically: " + Countries[0]);
    }
}