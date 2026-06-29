//class Node{
//    int data;
//    Node left,right;
//    Node(int data){
//        this.data=data;
//        left=right=null;
//    }
//}
//class TreeData{
//    Node root=null;
//    void inorder(Node node){
//        if(node!=null) {
//            inorder(node.left);
//            System.out.print(node.data + " ");
//            inorder(node.right);
//        }
//    }
//    void postorder(Node node){
//        if(node!=null) {
//            postorder(node.left);
//            postorder(node.right);
//            System.out.print(node.data + " ");
//        }
//    }
//    void preorder(Node node){
//        if(node!=null){
//            System.out.println(node.data);
//            preorder(node.left);
//            preorder(node.right);
//        }
//    }
//    public static void main(String args[]) {
//        TreeData tree = new TreeData();
//        tree.root = new Node(27);
//        tree.root.left= new Node(12);
//        tree.root.right = new Node(3);
//        tree.root.left.left= new Node(44);
//        tree.root.left.right= new Node(17);
//        tree.root.right.left= new Node(56);
//        System.out.println("Inorder traversal: ");
//        tree.inorder(tree.root);
//        System.out.println("Preorder traversal: ");
//        tree.preorder(tree.root);
//        System.out.println("Postorder traversal: ");
//        tree.postorder(tree.root);
//}}

//import java.util.Scanner;
//class BSTNode {
//    BSTNode left, right;
//    int data;
//    public BSTNode(int n) {
//        left = null;
//        right = null;
//        data = n;
//    }
//}
//public class tree {
//    static BSTNode root;
//    public tree() {
//        root = null;
//    }
//    private BSTNode insert(BSTNode node, int data) {
//        if(node == null)
//            node = new BSTNode(data);
//        else {
//            if(data <= node.data)
//                node.left = insert(node.left, data);
//            else
//                node.right = insert(node.right, data);
//        }
//        return node;
//    }
//    private boolean search(BSTNode r, int val) {
//        boolean found = false;
//        while ((r != null) && !found) {
//            int rval = r.data;
//            if(val < rval)
//                r = r.left;
//            else if (val > rval)
//                r = r.right;
//            else {
//                found = true;
//                break;
//            }
//            found = search(r, val);
//        }
//        return found;
//    }
//    void printTree(BSTNode node, String prefix) {
//        if(node == null)
//            return;
//        printTree(node.left , " " + prefix);
//        System.out.print(prefix + "--" + node.data + " ");
//        printTree(node.right , prefix);
//    }
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        tree bst = new tree();
//        root = bst.insert(root, 55);
//        root = bst.insert(root, 20);
//        root = bst.insert(root, 90);
//        root = bst.insert(root, 80);
//        root = bst.insert(root, 50);
//        root = bst.insert(root, 35);
//        root = bst.insert(root, 15);
//        root = bst.insert(root, 65);
//        System.out.print("Insertion Done");
//        System.out.print("\nBST:\n");
//        bst.printTree(root, "");
//        int ele = 80;
//        System.out.print("\nElement to be searched: " + ele);
//        System.out.println("\nElement found: " + bst.search(root, 80));
//    }
//}


