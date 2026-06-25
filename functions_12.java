//PRACTICE QUESTION 1
//WRITE A JAVA METHOD TO COMPUTE THE AVERAGE OF THREE NUMBERS

import java.util.*;
public class functions_12 {
    //FUNCTION TO GET THE AVERAGE OF THREE NUMBERS
    public static int avg(int a, int b, int c){
        int sum=a+b+c;
        int avg=sum/3;
        return avg;
    }
    //MAIN FUNCTION
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE FIRST NUMBER a:");
        int a=sc.nextInt();
        System.out.println("ENTER THE SECOND NUMBER b:");
        int b=sc.nextInt();
        System.out.println("ENTER THE THIRD NUMBER c:");
        int c=sc.nextInt();
        System.out.println("THE AVERAGE OF THREE NUMBERS IS: "+avg(a,b,c));
    }
    
}
