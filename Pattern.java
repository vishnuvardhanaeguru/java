import java.util.*;
public class Pattern{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no:");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int i;
        for (i = n; i<=m; i++) {
            for (int j = 1; j <=i; j++) {
             System.out.print(i+" ");
             if(i%j==0)
                System.out.print(j+" ");
            }
        }
    
}
}

