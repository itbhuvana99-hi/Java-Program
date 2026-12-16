/** the palindrome number is number which is given the same value when reversed , eg:151=151 */


import java.util.Scanner;
public class Palindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter No : ");
        int a=sc.nextInt();
        int reverse=0,temp;
        temp = a;
        while(temp>0){
            int digit = temp % 10;
            reverse = reverse  * 10 +digit;
            temp = temp / 10;
        }
        if(a == reverse){
            System.out.println("it is a palindrome");
        }
        else{
            System.out.println("it is not a palindrome");
        }
    }
}