//kth smallest element in bst
class TreeNode {
    int val;
    TreeNode left, right;
    int size; // Total nodes in subtree rooted at this node (including self)

    TreeNode(int val) {
        this.val = val;
        this.size = 1; // at least 1 (itself)
    }
}
class AugmentedBST {
    TreeNode root;

    // Insert value and update size
    public TreeNode insert(TreeNode node, int val) {
        if (node == null) return new TreeNode(val);

        if (val < node.val) {
            node.left = insert(node.left, val);
        } else {
            node.right = insert(node.right, val);
        }

        // Update size after insertion
        node.size = 1 + getSize(node.left) + getSize(node.right);
        return node;
    }

    public void insert(int val) {
        root = insert(root, val);
    }

    // Get kth smallest element
    public int kthSmallest(TreeNode node, int k) {
        int leftSize = getSize(node.left);

        if (k <= leftSize) {
            return kthSmallest(node.left, k);
        } else if (k == leftSize + 1) {
            return node.val;
        } else {
            return kthSmallest(node.right, k - leftSize - 1);
        }
    }

    public int kthSmallest(int k) {
        return kthSmallest(root, k);
    }

    private int getSize(TreeNode node) {
        return node == null ? 0 : node.size;
    }
}

public class kthsmallestinbst {
    public static void main(String[] args) {
        AugmentedBST tree = new AugmentedBST();
        tree.insert(5);
        tree.insert(3);
        tree.insert(6);
        tree.insert(2);
        tree.insert(4);
        tree.insert(1);

        System.out.println(tree.kthSmallest(3)); // Output: 3
    }
}
/*
 * Given the root of a binary search tree, and an integer k, return
 *  the kth smallest value (1-indexed) of all the values of the nodes in the tree.
 * Input: root = [3,1,4,null,2], k = 1  Output: 1
 * 
 * Input: root = [5,3,6,2,4,null,null,1], k = 3 Output: 3
 * Constraints:

The number of nodes in the tree is n.
1 <= k <= n <= 104
0 <= Node.val <= 104
 */