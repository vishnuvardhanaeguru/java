class Power {
    static void printTable(int i) {
        if (i > 5) {
             return; 
       }
         int num=i*i;
        System.out.print(num+" ");

         printTable(i + 1);
     }
     public static void main(String[] args) {
        printTable(1);
    }
}