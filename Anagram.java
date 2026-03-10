
import java.util.Arrays;

class Anagram {
    public static void main(String[] args) {
        String str1="army mary";
        String str2="armm yary";
        if(str1.length()==0 || str2.length()==0 || str1.length()!=str2.length()){
            System.out.println("not anagram");
        }
        else{
            char[] ch1=str1.toCharArray();
            char[] ch2=str2.toCharArray();
            Arrays.sort(ch1);
            Arrays.sort(ch2);
            int c=0;
            for (int i = 0; i < ch1.length; i++) {
                if(ch1[i]!=ch2[i]){
                    c=1;
                    break;
                }
            }
            if(c==0){
                System.out.println("anagram");
            }
            else{
                System.out.println("not anagram");
            }
        }
    }
}
