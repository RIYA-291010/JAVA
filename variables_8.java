/* Write a java program 
in which 
input 3 numbers: A,B,C.
You have to output 
the average of these 3 numbers. */
import java.util.*;
public class variables_8 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number A :");
        int A= sc.nextInt();
        System.out.println("Enter the second number B :");
        int B = sc.nextInt();
        System.out.println("Enter the third number C: ");
        int C = sc.nextInt();
        int sum = A+B+C;
        int avg= sum/3;
        System.out.println("The average of 3 numbers is : ");
        System.out.println(avg);
        

    }
    
}
