import java.util.Scanner;
class Conversion{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Byte Code: ");
        int a=sc.nextInt();
        double kb=a/1024.0;
        System.out.println(kb);
    }
}