public class Recursion {

   public static void printNumbers(int n){
      if(n==11)
        return;
      System.out.println(n+" "); 
      printNumbers(n+1);
    }
   public static void printNumbers2(int n){
      if(n==11)
        return;
      printNumbers2(n+1);
      System.out.print(n+" ");
    }
  
   public static void printDecresingNumber(int n){
      if(n==0)
        return;
      System.out.print(n+" "); 
      printDecresingNumber(n-1);
    }
   
   public static void printIncresingNumber(int n){
      if(n==0)
        return; 
      printIncresingNumber(n-1);
      
      System.out.print(n+" ");
    }
   
   public static void main(String args[]){
    printNumbers(1);
    printNumbers2(1);
   printDecresingNumber(25);
   System.out.println();
   printIncresingNumber(30);
   
       
   }

}

