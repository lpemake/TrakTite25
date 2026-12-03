public class BinaryTreeTest {
    public static void main(String[] args) {
        
        String merkit = "TIETORAKENTEETJAALGORITMITJAVAKIELELLA";

        TreeNode root = new TreeNode(merkit.charAt(0));

        for (int i = 1; i < merkit.length(); i++) {
            char c = merkit.charAt(i);
            TreeNode node = new TreeNode(c);
            TreeUtilities.insert(root, node);
        }

        // tulostuu aakkosjärjestyksessä
        TreeUtilities.inorder(root);

        // kokeillaan hakea
        TreeNode f = TreeUtilities.find(root, 'G');

        System.out.println();
        if (f == null)
            System.out.println("ei löydy");
        else
            System.out.println("löytyi " + f.data);
    }
}
