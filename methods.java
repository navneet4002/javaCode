import java.util.*;
public class methods{
    public static int product(int a,int b){
        int prod = a*b;
        return prod;
    }

    public static int fact(int n)
    {
        if (n==0|| n ==1)
        {
            return 1;
        }
        return n * fact(n-1);

    }
    public static int factorial(int m)
    {
        int fac=1;
        for(int i=1; i<=m ; i++)
        {
            fac = fac * i;
        }
        return fac;

    }
    public static int bionomialcoff(int n,int r)
    {
           int fact_n = factorial(n);
           int fact_r = factorial(r);
           int fact_nr = factorial(n-r);
            return fact_n/(fact_r * fact_nr );

    }
    public static void main(String args[]){

      //  int pro = product(10,5);
    //     IO.println("product is :"+ pro);
    //     IO.println("Enter the num to calculate factorial: ");
    //     //Scanner sc = new Scanner(System.in);
    //     int num = sc.nextInt();
    //     int factn=fact(num);
    //     IO.println("The factorial of "+ num + " is : "+ factn);

    //     int facc=factorial(num);
    //     IO.println("The factorial of " + num + " is " +facc);
    // 
        IO.print("Enter the value of n: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        IO.print("\nEnter the value of r: ");
        int r = sc.nextInt();
        IO.println("nCr :" +bionomialcoff(n, r));
        
    }
}