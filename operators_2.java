// UNARY ARITHMETIC OPERATORS
import java.util.*;
public class operators_2 {
    public static void main(String args[]){
        int a = 10;
        
    // INCREMENT OPERATOR
        int b= ++a;
        System.out.println("PRE INCREMENT IS GIVEN BY : ");
        System.out.println("A : " +a);  /*pre increment*/
        System.out.println("B : " +b); /*pre increment*/

        int c= a++;
        System.out.println("Post increment is given by : ");
        System.out.println("A : " +a); // post increment 
        System.out.println("C : " +c); // post increment

    // DECREMENT OPERATOR
        int d= --a;
        System.out.println("Pre decrement is given by : ");
        System.out.println("A : " + a); // pre decrement
        System.out.println("D : " +d);   


        int e= a--;
        System.out.println(" Post decrement is given by : ");
        System.out.println("A : " +a); // post decrement
        System.out.println("E : " +e);

    }
    
}
