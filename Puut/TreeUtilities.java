import java.util.*;

public class TreeUtilities {

    public static void preorder(TreeNode node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);            
            preorder(node.right);
        }
    }

    public static void inorder(TreeNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    public static void postorder(TreeNode node) {
        if (node != null) {
            postorder(node.left);            
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }

    public static void preorderStack(TreeNode node) {
        Stack<TreeNode> stack = new Stack<>();

        stack.push(node);

        do {
            TreeNode t = stack.pop();
            if (t != null) {
                System.out.print(t.data + " ");
                stack.push(t.right);
                stack.push(t.left);
            }

        } while (stack.size() != 0);
    }

    public static TreeNode find(TreeNode t, char c) {
        TreeNode found = null;

        while (t != null) {
            if ( c < t.data)
                t = t.left;
            else if (c > t.data)
                t = t.right;
            else {
                found = t;
                break;
            }
        }

        return found;
    }

    public static void insert(TreeNode t, TreeNode c) {
        TreeNode daddy = null;

        while (t != null) {
            daddy = t;
            if (c.data <= t.data)
                t = t.left;
            else 
                t = t.right;
        }

        if (c.data <= daddy.data)
            daddy.left = c;
        else
            daddy.right = c;
    }
}