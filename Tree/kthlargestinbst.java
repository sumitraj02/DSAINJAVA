class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

class Solution {
    private int count = 0;
    private int res = -1;

    public int kthLargest(Node root, int k) {
        inorder(root, k);
        return res;
    }

    private void inorder(Node root, int k) {
        if (root == null) return;

        inorder(root.right, k);

        count++;
        if (count == k) {
            res = root.data;
            return;
        }

        inorder(root.left, k);
    }
}

public class kthlargestinbst {
    public static void main(String[] args) {
        /*
              4
            /   \
           2     9
          / \   /
         1   3 5
        */

        Node root = new Node(4);
        root.left = new Node(2);
        root.right = new Node(9);
        root.left.left = new Node(1);
        root.left.right = new Node(3);
        root.right.left = new Node(5);

        Solution sol = new Solution();

        int k = 2;
        int result = sol.kthLargest(root, k);
        System.out.println(k + " th Largest Element in BST is: " + result);
    }
}
