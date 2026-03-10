public class pattern2 {
    public static void main(String[] args) {
        /*for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(j==1 || (i==3 && j==2) ||(i==3 && j==3)|| i==1 && j<=5 && i+j==6 || i==2 && j<=4 && i+j==6 ||i==4 && j<=4 && i+j==8 || i==5 && j<=5 && i+j==10)
                System.out.print("A");
                else
                System.out.print(" ");

            }
            System.out.println(" ");
        }*/
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print((i+j)+" ");

            }
            System.out.println(" ");
        }
        System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print((i-j)+" ");

            }
            System.out.println(" ");
        }
    }
}
