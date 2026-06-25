// ELSE IF STATEMENT
// CHECK WHETHER AN INDIVIDUAL IS A CHILD,TEENAGER OR AN ADULT
import java.util.*;
public class conditionals_4 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age of the individual: ");
        int age= sc.nextInt();

        if(age>=18){
            System.out.println("THE INDIVIDUAL IS AN ADULT");
        } else if (age>=13 && age<18){
            System.out.println("THE INDIBIDUAL IS A TEENAGER");
        } else{
            System.out.println("THE INDIVIDUAL IS A CHILD");
        }
    }
    
}
