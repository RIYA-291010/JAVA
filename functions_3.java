// CALL BY VALUE(IN JAVA)

//WRITE A PROGRAM TO SWAP TWO NUMBERS
import java.util.*;
public class functions_3 {

    public static void swap(int a, int b){
        //SWAP CODE
        int temp=a;
        a=b;
        b=temp;

        System.out.println("THE VALUES OF THE NUMBERS a & b AFTER SWAPPING ARE AS FOLLOW:");
        System.out.println("THE VALUE OF a is : "+a);
        System.out.println("THE VALUE OF b is : "+b);


    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF FIRST NUMBER a: ");
        int a=sc.nextInt();
        System.out.println("ENTER THE VALUE OF SECOND NUMBER b:");
        int b =sc.nextInt();

        swap(a,b);
        //System.out.println("THE VALUES OF THE NUMBERS a & b AFTER SWAPPING ARE AS FOLLOW:");
        ///System.out.println("THE VALUE OF a is : "+a);
        //System.out.println("THE VALUE OF b is : "+b);


    }
    
}
