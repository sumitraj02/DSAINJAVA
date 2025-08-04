// import java.util.*;

// public class majority {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         int n;
//         n=sc.nextInt();
//         int[] nums =new int[n];
//         for(int i=0;i<n;i++){
//             nums[i]=sc.nextInt();
//         }
//         System.out.println(majorityElement(nums));


//     }

//     static int majorityElement(int[] nums) {
//         int count = 0;
//         int candidate = 0;

//         for (int num : nums) {
//             if (count == 0) {
//                 candidate = num;
//             }

//             count += (num == candidate) ? 1 : -1;
//         }

//         return candidate;
//     }
// }

///majority element using HashMap
import java.util.*;

 class majority{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr={2,2,2,7,8,8,8,9,8};
        System.out.println(majorityElement(arr));
    }
    static int majorityElement(int[] arr){
        Map<Integer,Integer> map= new HashMap<>();
        int majority=arr.length/2;
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        
            if(map.get(num)>majority){
                return num;
            }
        }
        return -1;
    }
    
}
