import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class firstrepeatingelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        
       
       int[] arr = new int[n];
       
        
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        Set<Integer> seen = new HashSet<>();
        int repeat=-1;
        
        for(int i=n-1;i>=0;i--){
            if(seen.contains(arr[i])){
                repeat=arr[i];
            }else{
                seen.add(arr[i]);
            }
        }
        
        if(repeat!=-1){
            System.out.println("The first repeating element is "+repeat);
        }else{
        System.out.println("There are no repeating elements");
        }
    }
}
