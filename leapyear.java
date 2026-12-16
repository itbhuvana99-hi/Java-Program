import java.util.Scanner;
class Leapyear{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Year: ");
        int Year=sc.nextInt();
        if(Year%400==0){
            System.out.println("Leap Year");
        }
        else{
            System.out.println("Not Leap Year");
        }
    }

}