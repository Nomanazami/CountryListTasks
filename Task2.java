// print country name and position find by user input 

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