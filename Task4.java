// print last country name in alphaetical order // SORTIN ARRAY

import java.util.Scanner;
import java.util.Arrays;

public class Task3 {

    public static void main(String[] args) {

        String[] Countries = {"USA", "Canada", "Mexico", "Brazil","Pakistan", "Argentina",};
        // Arrays.sort(Countries);          we apply userdefine fn of sorting arr
        String temp;

        for(int i =0 ; i<Countries.length ; i++){
            for(int j= i+1; j < Countries.length ; j++){ 


                if(Countries[i].compareTo(Countries[j]) < 0){   //right string bada hai

                    temp = Countries[i];
                    Countries[i] = Countries[j];
                    Countries[j] = temp;
                }

            }
        }
     for(int i =0 ; i< Countries.length ; i++){
        System.out.println("Countries in Alphabetical Order: " + Countries[i] + "");

     }
      System.out.println("\nLast country alphabetically: " + Countries[0]);
    }
}