class Reverse{
    static String rev(String str){
        if(str.length()==0){
            return str;
        }
        String s=rev(str.substring(1));
        return s+str.charAt(0);
       }
       public static void main(String[] args) {
        System.out.println(rev("java"));
       }
}
