import java.util.*;

class sticklerthief{
    static int findmaxsum(int[] arr){
        int n=arr.length;
        int[] memset= new int[n+1];
        Arrays.fill(memset,-1);
        return helper(arr,memset,n);
    }
    private static  int  helper(int [] arr,int[] memset,int n){
        if(n<=0) return 0;
        if(n==1) return arr[0];
        if(memset[n]!=-1) return memset[n];
        int pick = arr[n - 1] + helper(arr, memset,n-2);
        int notPick = helper(arr, memset,n-1);

        // Store the max of two choices in the memo array and return it
        memset[n] = Math.max(pick, notPick);
        return memset[n]; 
    }






    // private static int recursivesum(int[] arr,int n){
    //     if(n<=0) return 0;
    //     if(n==1) return arr[0];
    //     int pick=arr[n-1]+recursivesum(arr, n-2);
    //     int nopick=recursivesum(arr, n-1);
    //     return Math.max(pick,nopick);
    // }
    // static int findmaxsum(int[] arr){
    //     int n=arr.length;
    //     return recursivesum(arr,n);
        
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr={4,4,4,4};
        System.out.println(findmaxsum(arr));

    }
}