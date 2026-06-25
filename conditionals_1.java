// IF ELSE STATEMENT
// CODE TO DETERMINE WHETHER AN INDIVIDUAL IS AN ADULT OR NOT 

import java.util.*;
public class conditionals_1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age of the individual: ");
        int age = sc.nextInt();

        if (age>=18){
            System.out.println("THE INDIVIDUAL IS AN ADULT");
        }
        else{
            System.out.println("THE INDIVIDUAL IS NOT AN ADULT");
        }

    }
}
