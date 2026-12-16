/** A */


import java.util.Scanner;
public class Armstrong{
    public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            num=sc.nextInt();
            temp = num;
            original = num;
            while(temp>0){
                int digit = temp % 10;
                len ++;
                temp = temp / 10;
            }
            while(original>0){
                int digit=original %10;
                sum +=(int) Math.pow(digit,len);
                //Math.pow(digit,len);
                original = original / 10;
            }
            if(sum==num){
                System.out.println(num+" is an Armstrong number.");
            }
            else{
                System.out.println(num+" is not an Armstrong number.");
            }

    }
}