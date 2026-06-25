/*ARITHMETIC OPERATORS */
import java.util.*;
public class operators_1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number A: ");
        float A= sc.nextFloat();
        System.out.println("Enter the second number B :");
        float B = sc.nextFloat();
        float add= A+B;
        System.out.println("add = " +add);
        float sub= A-B;
        System.out.println("subtract = " +sub);
        float prod= A*B;
        System.out.println("Product = " +prod);
        float div= A/B;
        System.out.println("Divide = " +div);
        float mod=A%B;
        System.out.println("Remainder = " +mod);
        
    }
}