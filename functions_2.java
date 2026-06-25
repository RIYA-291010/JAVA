//SYNTAX OF FUNCTIONS WITH PARAMETERS(ALSO PARAMETERS VS ARGUEMENTS)

/* returntype name(type param1, type param2){
    //body
    return statement}
*/

//WRITE A PROGRAM TO CALCULATE THE SUM OF TWO NUMBERS
import java.util.*;
public class functions_2 {
    public static int calculatesum(int a,int b){// int a and int b are PARAMETERS OR FORMAL PARAMETERS
        int sum= a+b;
        return sum;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF FIRST NUMBER a:");
        int a=sc.nextInt();
        System.out.println("ENTER THE VALUE OF SECOND NUMBER b:");
        int b=sc.nextInt();
        int sum=calculatesum(a, b);//function call with a and b as ARGUEMENTS OR ACTUAL PARAMETERS
        System.out.println("THE SUM OF TWO NUMBERS IS: "+sum);

    }
    
}
