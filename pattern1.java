class pattern1{
    public static void main(String[] args) {
        /*for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        
        System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(i+""+j+" ");
            }
            System.out.println(" ");
        }
        System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(i);
            }
            System.out.println(" ");
        }
         System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(j);
            }
            System.out.println(" ");
        }
         System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i<=j)
                System.out.print("* ");
                else
                System.out.println("");

            }
            System.out.println("");
        }
         System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i>=j)
                System.out.print("* ");
                else
                System.out.println("");

            }
            System.out.println("");
        }
         System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i+j>=6)
                System.out.print("* ");
                else
                System.out.print(" ");

            }
            System.out.println("");
        }
        System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i+j>=6)
                System.out.print(i+" ");
                else
                System.out.print(" ");

            }
            System.out.println("");
        }
         System.out.println("\n");
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i+j>=6)
                System.out.print(j+" ");
                else
                System.out.print(" ");

            }
            System.out.println("");
        }
         System.out.println("\n");
        for(int i=1;i<=5;i+=2){
            for(int j=1;j<=5;j+=2){
                if(i>=j)
                System.out.print("* ");
                else
                System.out.print(" ");


            }
            System.out.println("");
        }
        
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i<=j)
                System.out.print("* ");
                else
                System.out.print(" ");

            }
            System.out.println("");
        }
           
            for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i>=j)
                System.out.print("* ");
                else
                System.out.print(" ");

            }
            System.out.println(" ");
        } 

            for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if((i==1) || (i==5) || i==2 && j!=3 ||i==4 && j!=3 ||i==3 && j==3)
                System.out.print("* ");
                else
                System.out.print(" ");

            }
            System.out.println(" ");
        } */
       for(int i=1;i<=30;i++){
            for(int j=1;j<=30;j++){
                if((i==1) || (i==5) || (i==2 && j==5) || j+=5)
                System.out.print("*");
                else
                System.out.print(" ");

            }
            System.out.println("");
    }
}
}
