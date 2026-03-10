class pattern5 {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        for(int i=2;i<arr.length;i++){
            for(int j=2;j<arr.length+2;j++){
                if(i<=j)
                System.out.print(j+""+i+" ");
                else
                System.out.print("   ");

            }
            System.out.println("");
        }
    }
}
