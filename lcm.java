public class Lcm{
    public static void main(String[] args){
        int a=10;
        int b=12;
        while(b!=0){
        // Math.max(a,b);
            int temp=b;
            b=a % b;
            a = temp;
        }
        int lcm=(a*b)/a;
        System.out.println(lcm);
    }
}










//**LCM another method */

public class Lcm{
    public static void main(String [] args){
        int a=12;
        int b=18;
        int c=1;
        int l=Math.max(a,b);         //(a>b) ? a : b;   (te)
        for (int i=2;i<=l;i++){
            c*=i;
        }

    }
    System.out.print("LCM is" +c);
}