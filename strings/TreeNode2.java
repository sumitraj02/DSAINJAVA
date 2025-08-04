//complete the remaining part of the code
import java.util.*;

class TreeNode2 {
    int val;
TreeNode2 left;
TreeNode2 right;
TreeNode2() {}
TreeNode2(int val) { this.val = val; }
TreeNode2(int val, TreeNode2 left, TreeNode2 right) {
    this.val = val;
    this.left = left;
    this.right = right;
}


public synchronized List<Integer> inorderTraversal(TreeNode2 root) {
    List<Integer> arr = new ArrayList<>();
    Stack<TreeNode2> stack = new Stack<>();
    TreeNode2 curr=root;
    while(curr!=null||!stack.isEmpty()){
        while(curr!=null){
            stack.push(curr);
            curr=curr.left;
        }
        curr = stack.pop();

        arr.add(curr.val);

        curr=curr.right;

    }
    return arr;
    
}
/*Input: root = [1,null,2,3]

Output: [1,3,2] */

public static void main(String[] args) {
    // Example usage
    TreeNode2 root = new TreeNode2(1);
    root.right = new TreeNode2(2, new TreeNode2(3), null);
    
    TreeNode2 solution = new TreeNode2();
    List<Integer> result = solution.inorderTraversal(root);
    
    System.out.println(result); // Output: [1, 3, 2]
}
}
    
