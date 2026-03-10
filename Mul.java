class Mul{
    static void mul(int n,int i){
        if(i>10){
            return;
        }
        System.out.println(n+" X "+i+" = "+n*i);
        mul(n, i+1);
    }
    public static void main(String[] args) {
        mul(5, 1);
    }
}
