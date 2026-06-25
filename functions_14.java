//PRACTICE QUESTION 3
/*WRITE A JAVA PROGRAM TO CHECK IF A NUMBER IS A  PALINDROME OR NOT .
  (A number is called a palindrome if the number is equal to the reverse of a number.
    e.g., 121 is a palindrome because the reverse of 121 is 121 itself.
    On the other hand,321 is not a palindrome because the reverse of 321 is 123, which is not equal to 321.) */

import java.util.*;
public class functions_14 {

    //FUNCTION TO DETERMINE WHETHER THE NUMBER IS PALINDROME OR NOT.
    public static boolean isPalindrome(int n){
        int mynum=n;  //mynum is defined because later on we get changes in n and for if condition original n is required.
        int rev=0;
        while(n>0){
            int ld=n%10;
            rev=(rev*10)+ld;
            n=n/10;
        }System.out.println("THE REVERSE OF THE NUMBER IS: "+rev);{
            if(mynum==rev){
            return true;
            
            }
            else{
                return false;
            }
        }    
    }

    //MAIN FUNCTION
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("ENTER THE NUMBER n:");
        int n=sc.nextInt();
        System.out.println("THE STATUS FOR THE NUMBER TO BE A PALINDROME IS:" +isPalindrome(n));
    }
    
}
