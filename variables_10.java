/* Enter cost of 3 items from the user
(using float data type)- 
a pencil, a pen and an eraser.
You have to output hte total cost of the items back to the user as their bill.
Also, add 18% GST TAX to the items in the bill as an advanced bill.*/

import java.util.*;
public class variables_10 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the cost of the pen :");
        float pen= sc.nextFloat();
        System.out.println("Enter the cost of pencil: ");
        Float pencil = sc.nextFloat();
        System.out.println("Enter the cost of eraser: ");
        Float eraser= sc.nextFloat();
        float total= pen+pencil+eraser;
        System.out.println("The total cost of all the items is : ");
        System.out.println(total);
        //ADD 18% GST TAX ON THE TOTAL BILL
        float newbill= total+(0.18f*total);
        System.out.println("THE ADVANCED BILL AFTER ADDING GST TAX IS : ");
         System.out.println(newbill);
         
    }
    
}
