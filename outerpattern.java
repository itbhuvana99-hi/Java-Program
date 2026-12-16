class Outter{
    public static void main(String[] args){
        for(int i=0;i<5;i++){
            System.out.print("Row"+(i+1)+" ");
            for(int j=0;j<5;j++){
            if(i==0 || i==4 || j==0 || j==4){
                    System.out.print(" * ");
                }
            }
            System.out.println("");
        }
    }
}