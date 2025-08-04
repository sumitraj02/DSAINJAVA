import java.util.*;

class romantointeger{
    public static void main(String [] args){
        // Scanner scaa= new Scanner(System.in);
        // String str=sc.nextLine();
        String str="LVIII";
        romantoInteger(str);
        System.out.println(romantoInteger(str));
    }
    static int romantoInteger(String str){
        Map<Character,Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        int res=map.get(str.charAt(str.length()-1));
        for(int i=str.length()-2;i>=0;i--){
            if(map.get(str.charAt(i))<map.get(str.charAt(i+1))){
                res-=map.get(str.charAt(i));
            }else{
                res+=map.get(str.charAt(i));
            }
        }
        return res;
    }
}