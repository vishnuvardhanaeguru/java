class sum {
    public static void printNumbers(int n){
      if(n==11)
        return n;
      return printNumbers(n-1)+n;
    }
    public static void main(String[] args) {
        printNumbers(1);
    }
}
