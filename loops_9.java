// DO WHILE LOOP
// PRINT HELLO WORLD N TIMES BY TAKING INPUT FOR N FROM THE USER

import java.util.*;
public class loops_9 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of N : ");
        int n = sc.nextInt();
        int counter=1;
        do{
            System.out.println("HELLO WORLD!");
            counter++;
        }while(counter<=n);
    }
    
}
