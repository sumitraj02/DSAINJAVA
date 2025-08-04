import java.util.*;
//ceheck for balanced parenthesis

public class checkbalancedparenthesis {
    public static boolean checkbalance(String str1){
        int c=0;
        char[] ch=str1.toCharArray();
        int n=str1.length();
        for(int i=0;i<n;i++){
            if(ch[i]=='{'||ch[i]=='('||ch[i]=='['){
                c=c+1;
            }
            if(ch[i]==')'||ch[i]=='}'||ch[i]==']'){
                c=c-1;
            }
        }
        return c==0?true:false;
    }
    
    public static void main(String[] args){
      //  Scanner sc = new Scanner(System.in);
        String str1="{(())}{}}{]}";
        String str2="({})";

        if(checkbalance(str2)){
            System.out.println("balanced");
        }else{
            System.out.println("not balanced");
        }

    }
    
}
