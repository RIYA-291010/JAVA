// WRITE A PROGRAM TO CONVERT A BINARY NUMBER TO DECIMAL
import java.util.*;
public class functions_10 {

    public static void bintodec(int binN){
        int mynum=binN;
        int pow=0;
        int dec=0;
        while(binN>0){
            int ld= binN%10;
            dec = (int) (dec + (ld*Math.pow(2,pow)));

            pow++;
            binN= binN/10;   //remove last digit
        }System.out.println("THE DECIMAL CONVERSION OF THE GIVEN BINARY NUMBER "+mynum+" IS: "+dec);
    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE BINARY NUMBER:");
        int binN=sc.nextInt();
        bintodec(binN);

    }
}
