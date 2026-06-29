//import java.util.*;
//class TreeNode{
//    int data;
//    TreeNode left,right;
//    TreeNode(int data){
//        this.right=this.left=null;
//        this.data=data;
//    }
//}
//class Tree{
//    static void indisplay(TreeNode root){
//        if(root==null) return;
//        indisplay(root.left);
//        System.out.print(root.data+"-->");
//        indisplay(root.right);
//    }
//    static void predisplay(TreeNode root){
//        if(root==null) return;
//        System.out.print(root.data+"-->");
//        predisplay(root.left);
//        predisplay(root.right);
//    }
//    static void postdisplay(TreeNode root){
//        if(root==null) return;
//        postdisplay(root.left);
//        postdisplay(root.right);
//        System.out.print(root.data+"-->");
//    }
//    public static void main(String args[]){
//        TreeNode root=new TreeNode(1);
//        root.left=new TreeNode(2);
//        root.right=new TreeNode(3);
//        root.left.left=new TreeNode(4);
//        root.left.right=new TreeNode(5);
//        root.right.left=new TreeNode(6);
//        root.right.right=new TreeNode(7);
//        indisplay(root);
//        System.out.println();
//        predisplay(root);
//        System.out.println();
//        postdisplay(root);
//    }
//}
import java.util.*;
//class TreeNode{
//    int data;
//    TreeNode left,right;
//    TreeNode(int data){
//        this.right=this.left=null;
//        this.data=data;
//    }
//}
//class Tree{
//    static void display(TreeNode root){
//        if(root==null) return;
//        System.out.print(root.data);
//        if(root.left!=null) System.out.print("-->"+root.left.data);
//        else System.out.print("--> NULL");
//        if(root.right!=null) System.out.print("-->"+root.right.data);
//        else System.out.print("--> NULL");
//        System.out.println();
//        display(root.left);
//        display(root.right);
//    }
//    static int count(TreeNode root){
//        if(root==null) return 0;
//        int l=1+count(root.left);
//        int r=1+count(root.right);
//        return l+r+1;
//    }
//    static int max(TreeNode root){
//        if(root==null) return Integer.MIN_VALUE;
//
//        int maxl=max(root.left);
//        int maxr=max(root.right);
//        return Math.max(root.data,Math.max(maxl,maxr));
//    }
//    static  int sumnode(TreeNode root){
//        if(root==null) return 0;
//        return root.data+sumnode(root.right)+sumnode(root.right);
//    }
//    static  int height(TreeNode root){
//        if(root==null) return 0;
//        return 1+Math.max(height(root.right),height(root.left));
//    }
//    public static void main(String args[]){
//        TreeNode root=new TreeNode(1);
//        root.left=new TreeNode(2);
//        root.right=new TreeNode(3);
//        root.left.left=new TreeNode(4);
//        root.left.right=new TreeNode(5);
//        root.right.left=new TreeNode(6);
//        root.right.right=new TreeNode(7);
//        display(root);
//        System.out.println(count(root));
//        System.out.println(max(root));
//        System.out.println(sumnode(root));
//        System.out.println(height(root));
//    }
//}

//LEVEL ORDER
//class TreeNode{
//    int data;
//    TreeNode left,right;
//    TreeNode(int data){
//        this.right=this.left=null;
//        this.data=data;
//    }
//}
//class Tree{
//    static void display(TreeNode root) {
//        Queue<TreeNode> q = new LinkedList<>();
//        if(root==null) return;;
//        q.add(root);
//        while(!q.isEmpty()){
//            TreeNode curr=q.poll();
//            System.out.println(curr.data);
//            if(curr.left!=null) q.add(curr.left);
//            if(curr.right!=null) q.add(curr.right);
//        }
//    }
//    public static void main(String args[]){
//        TreeNode root=new TreeNode(1);
//        root.left=new TreeNode(2);
//        root.right=new TreeNode(3);
//        root.left.left=new TreeNode(4);
//        root.left.right=new TreeNode(5);
//        root.right.left=new TreeNode(6);
//        root.right.right=new TreeNode(7);
//        display(root);
//    }
//}

////LEFT VIEW OF TREE
//class TreeNode{
//    int data;
//    TreeNode left,right;
//    TreeNode(int data){
//        this.right=this.left=null;
//        this.data=data;
//    }
//}
//class Tree{
//    static int maxlevel = 0;
//    static void display(TreeNode root) {
//        Queue<TreeNode> q = new LinkedList<>();
//        if(root==null) return;;
//        q.add(root);
//        while (!q.isEmpty()) {
//            int s = q.size();
//            int i = 0;
//            while (s > 0) {
//                TreeNode curr = q.poll();
//                if (i == 0) {
//                    System.out.print(curr.data + " ");
//                }
//                if (curr.left != null) q.add(curr.left);
//                if (curr.right != null) q.add(curr.right);
//                s--;
//                i++;
//        }}
//    }
//    static void leftViewDFS(TreeNode root, int level)
//    {
//        if(root==null) return;
//        if(level>maxlevel){
//            System.out.print(root.data);
//            maxlevel=level;
//        }
//        leftViewDFS(root.left,level+1);
//        leftViewDFS(root.right,level+1);
//    }
//    static void rightViewDFS(TreeNode root, int level)
//    {
//        if(root==null) return;
//        if(level>maxlevel){
//            System.out.print(root.data);
//            maxlevel=level;
//        }
//        rightViewDFS(root.right,level+1);
//        rightViewDFS(root.left,level+1);
//
//    }
//    static void topView()
//    public static void main(String args[]){
//        TreeNode root=new TreeNode(1);
//        root.left=new TreeNode(2);
//        root.right=new TreeNode(3);
//        root.left.left=new TreeNode(4);
//        root.left.right=new TreeNode(5);
//        root.right.left=new TreeNode(6);
//        root.right.right=new TreeNode(7);
//        display(root);
//        System.out.println();
//        leftViewDFS(root,1);
//        rightViewDFS(root,1);
//    }
//}
//
//import java.util.*;
//
//class TreeNode {
//    int data;
//    TreeNode left, right;
//    TreeNode(int data) {
//        this.data = data;
//        left = right = null;
//    }
//}
//
//class Pair {
//    TreeNode node;
//    int hd; // horizontal distance
//    Pair(TreeNode n, int h) {
//        node = n;
//        hd = h;
//    }
//}
//
//class TreeViews {
//
//    static void topView(TreeNode root) {
//        if (root == null) return;
//
//        Queue<Pair> q = new LinkedList<>();
//        Map<Integer, Integer> map = new TreeMap<>();
//
//        q.add(new Pair(root, 0));
//
//        while (!q.isEmpty()) {
//            Pair p = q.poll();
//            if (!map.containsKey(p.hd)) {
//                map.put(p.hd, p.node.data);
//            }
//            if (p.node.left != null) q.add(new Pair(p.node.left, p.hd - 10));
//            if (p.node.right != null) q.add(new Pair(p.node.right, p.hd + 10));
//        }
//
//        System.out.print("Top View: ");
//        for (int val : map.values()) {
//            System.out.print(val + " ");
//        }
//        System.out.println();
//    }
//
//    static void bottomView(TreeNode root) {
//        if (root == null) return;
//
//        Queue<Pair> q = new LinkedList<>();
//        Map<Integer, Integer> map = new TreeMap<>();
//
//        q.add(new Pair(root, 0));
//
//        while (!q.isEmpty()) {
//            Pair p = q.poll();
//            map.put(p.hd, p.node.data); // overwrite for bottom view
//            if (p.node.left != null) q.add(new Pair(p.node.left, p.hd - 10));
//            if (p.node.right != null) q.add(new Pair(p.node.right, p.hd + 10));
//        }
//
//        System.out.print("Bottom View: ");
//        for (int val : map.values()) {
//            System.out.print(val + " ");
//        }
//        System.out.println();
//    }
//
//    public static void main(String[] args) {
//        TreeNode root = new TreeNode(1);
//        root.left = new TreeNode(2);
//        root.right = new TreeNode(3);
//        root.left.left = new TreeNode(4);
//        root.left.right = new TreeNode(5);
//        root.right.left = new TreeNode(6);
//        root.right.right = new TreeNode(7);
//
//        topView(root);
//        bottomView(root);
//    }
//}
