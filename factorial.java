/** the factorial of a number is the product of all positive integers less than or equal to that number. */


//package Day3;

import java.util.Scanner;
public class Factorial{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Num : ");
        int a=sc.nextInt();
        System.out.println("factorial of"+a+"is"+"="+factorial(a));
        //sc.close();
    }
    public static int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        return n*factorial(n-1);
    }
}