import java.util.Scanner;
class currency{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter amount: ");
        int amt=sc.nextInt();
        double usd=82.73;
        System.out.println(amt*usd);
    }
}