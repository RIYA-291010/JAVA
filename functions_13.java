//PRACTICE QUESTION 2
/*Write a method named isEven that accepts an int argument.
The method should return true if the argument is even,
or false otherwise.
Also write a program to test your method.  */

import java.util.*;
public class functions_13 {
    // FUNCTION ISEVEN
    public static boolean isEven(int n){
        if(n%2==0){
            return true;
        }return false;
    }
    //MAIN FUNCTION
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER n:");
        int n=sc.nextInt();
        System.out.println("THE STATUS OF THE NUMBER FOR BEING AN EVEN NUMBER IS:" +isEven(n));
    }
    
}
