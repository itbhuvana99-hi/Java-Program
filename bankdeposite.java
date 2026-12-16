import java.util.Scanner;
class Bank{
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        float A,CI;
        
        //System.out.print("Enter C.I : ");
        //int a=sc.nextInt();
        System.out.print("Enter Principal : ");
        int p=sc.nextInt();
        System.out.print("Enter Percentage : ");
        int r=sc.nextInt();
        System.out.print("Enter year : ");
        int n=sc.nextInt();

        A = (float) (p*Math.pow(1+r/100.0,n));
        CI= A-p;
        System.out.println("Amount: " + A);
        System.out.println("Compound Interest: " + CI);
    }
}