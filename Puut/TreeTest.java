public class TreeTest {
    public static void main(String[] args) {
        
        TreeNode a = new TreeNode('A');
        TreeNode b = new TreeNode('B');
        TreeNode c = new TreeNode('C');
        TreeNode d = new TreeNode('D');
        TreeNode e = new TreeNode('E');
        TreeNode f = new TreeNode('F');
        TreeNode g = new TreeNode('G');

        TreeNode root = a;

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

        System.out.println("ESIJÄRJESTYS--------");
        TreeUtilities.preorder(root);
        System.out.println();

        System.out.println("ESIJÄRJESTYS PINO-------");
        TreeUtilities.preorderStack(root);
        System.out.println();        

        System.out.println("SISÄJÄRJESTYS--------");
        TreeUtilities.inorder(root); 
        System.out.println(); 
        
        System.out.println("JÄLKIJÄRJESTYS--------");
        TreeUtilities.postorder(root); 
        System.out.println();         

    }
}