//PRACTICE QUESTION 4
/*Write a Java method to compute the sum of the digits in an integer.
(Hint: Approach this question in the following way: 
  a.Take a variable sum = 0
  b.Find the last digit of the number
  c.Add it to the sum
  d.Repeat a & b until the number becomes 0 ).   */

import java.util.*;
public class functions_15 {

    //function to get the sum of digits in an integer
    public static int sumofdigits(int n){
        int sum=0;
        int ld=0;
        while(n>0){
            ld=n%10;
            sum=sum+ld;
            n=n/10;
        }return sum;
        
    }

    //MAIN FUNCTION
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER n: ");
        int n=sc.nextInt();
        System.out.println("THE SUM OF THE DIGITS OF THE GIVEN NUMBER IS: "+sumofdigits(n));
        

    }
    
}
