//WRITE A PROGRAM TO FIND THE BINOMIAL COEFFICIENT
// BC(n,r)=n!/{r!*(n-r)!}

import java.util.*;
public class functions_6 {

    public static int factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        return fact;
    }

    public static int bincoeff(int n,int r){
        int n_fact = factorial(n);
        int r_fact= factorial(r);
        int nmr_fact= factorial(n-r);

        int bcoeff= n_fact/(r_fact*nmr_fact);

        return bcoeff;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF n:");
        int n = sc.nextInt();
        System.out.println("ENTER THE VALUE OF r:");
        int r= sc.nextInt();

        System.out.println("THE BINOMIAL COEFFICIENT FOR "+n+" AND "+r+" IS :");
        System.out.println(bincoeff(n,r));

    }
    
}
