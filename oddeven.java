import java.util.Scanner;
class OddEven{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter No: ");
        int No=sc.nextInt();
        if(No%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}