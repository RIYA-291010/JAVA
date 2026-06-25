//WRITE A PROGRAM TO CONVERT A DECIMAL NUMBER TO BINARY NUMBER
import java.util.*;
public class functions_11 {
    public static void dectobin(int decN){
        int mynum= decN;
        int pow=0;
        int bin=0;
        while(decN>0){
            int rem=decN%2;
            bin=(int)(bin+(rem)*Math.pow(10,pow));

            pow++;
            decN=decN/2;


        }System.out.println("THE BINARY CONVERSION FOR GIVEN DECIMAL NUMBER "+mynum+" IS "+bin);
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE DECIMAL NUMBER:");
        int decN=sc.nextInt();
        dectobin(decN);
    }
    
}
