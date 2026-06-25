// ELSE IF STATEMENT
// CODE FOR INCOME TAX CALCULATOR
/* INCOME < 5L
     0% TAX
  INCOME B/W 5L AND 10L
     20% TAX
  INCOME > 10L
    30%TAX */

import java.util.*;
public class conditionals_5 {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER THE INCOME PER ANNUM: ");
        int income = sc.nextInt();

        if(income<500000){
            System.out.println("NO NEED TO PAY ANY TAX");
        } else if (income>=500000 && income<1000000){
            System.out.println("USER HAVE TO PAY TAX");
            int tax=(int)(0.2*income);
            System.out.println("THE TAX TO BE PAID BY THE USER IS " +tax);
        } else{
            System.out.println("USER HAVE TO PAY TAX");
            int tax=(int)(0.3*income);
            System.out.println("THE TAX TO BE PAID BY THE USER IS " +tax);
        }
    }
    
}
