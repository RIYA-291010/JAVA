//WRITE A PROGRAM TO GET PRODUCT OF TWO NUMBERS
import java.util.*;
public class functions_4 {
    public static int calculateproduct(int num1, int num2){
        int product = num1*num2;
        return product;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF FIRST NUMBER num1: ");
        int num1=sc.nextInt();
        System.out.println("ENTER THE VALUE OF SECOND NUMBER num2:");
        int num2=sc.nextInt();
        int ans= calculateproduct(num1,num2);
        System.out.println("THE PRODUCT OF TWO NUMBERS IS : "+ans);
    }
    
}
