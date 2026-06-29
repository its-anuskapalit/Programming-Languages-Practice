//import java.util.Scanner;
//
//class BTree {
//
//    private static class Node {
//        int value;
//        Node left;
//        Node right;
//
//        public Node(int value) {
//            this.value = value;
//        }
//    }
//
//    private Node root;
//
//    // insert elements
//    public void populate(Scanner scanner) {
//        System.out.println("Enter the root Node: ");
//        int value = scanner.nextInt();
//        root = new Node(value);
//        populate(scanner, root);
//    }
//
//    private void populate(Scanner scanner, Node node) {
//        System.out.println("Do you want to enter left of " + node.value + "? (true/false)");
//        boolean left = scanner.nextBoolean();
//        if (left) {
//            System.out.println("Enter the value of the left of " + node.value);
//            int value = scanner.nextInt();
//            node.left = new Node(value);
//            populate(scanner, node.left);
//        }
//
//        System.out.println("Do you want to enter right of " + node.value + "? (true/false)");
//        boolean right = scanner.nextBoolean();
//        if (right) {
//            System.out.println("Enter the value of the right of " + node.value);
//            int value = scanner.nextInt();
//            node.right = new Node(value);
//            populate(scanner, node.right);
//        }
//    }
//
//    public void display() {
//        display(this.root, "");
//    }
//
//    private void display(Node node, String indent) {
//        if (node == null) {
//            return;
//        }
//        System.out.println(indent + node.value);
//        display(node.left, indent + "\t");
//        display(node.right, indent + "\t");
//    }
//
//    public void prettyDisplay() {
//        prettyDisplay(root, 0);
//    }
//
//    private void prettyDisplay(Node node, int level) {
//        if (node == null) {
//            return;
//        }
//
//        prettyDisplay(node.right, level + 1);
//
//        if (level != 0) {
//            for (int i = 0; i < level - 1; i++) {
//                System.out.print("|\t\t");
//            }
//            System.out.println("|------->" + node.value);
//        } else {
//            System.out.println(node.value);
//        }
//        prettyDisplay(node.left, level + 1);
//    }
//
//    public void preOrder() {
//        preOrder(root);
//        System.out.println();
//    }
//
//    private void preOrder(Node node) {
//        if (node == null) {
//            return;
//        }
//        System.out.print(node.value + " ");
//        preOrder(node.left);
//        preOrder(node.right);
//    }
//
//    public void inOrder() {
//        inOrder(root);
//        System.out.println();
//    }
//
//    private void inOrder(Node node) {
//        if (node == null) {
//            return;
//        }
//        inOrder(node.left);
//        System.out.print(node.value + " ");
//        inOrder(node.right);
//    }
//
//    public void postOrder() {
//        postOrder(root);
//        System.out.println();
//    }
//
//    private void postOrder(Node node) {
//        if (node == null) {
//            return;
//        }
//        postOrder(node.left);
//        postOrder(node.right);
//        System.out.print(node.value + " ");
//    }
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        BTree tree = new BTree();
//        tree.populate(scanner);
//
//        System.out.println("Tree Display:");
//        tree.display();
//
//        System.out.println("\nPretty Tree Display:");
//        tree.prettyDisplay();
//
//        System.out.println("\nPreOrder Traversal:");
//        tree.preOrder();
//
//        System.out.println("InOrder Traversal:");
//        tree.inOrder();
//
//        System.out.println("PostOrder Traversal:");
//        tree.postOrder();
//
//        scanner.close();
//    }
//}

import java.util.Scanner;
class BST {
    public class Node {
        private int value;
        private Node left;
        private Node right;
        private int height;

        public Node(int value) {
            this.value = value;
            this.height = 0;  // Initialize height to 0 for new nodes
        }

        public int getValue() {
            return value;
        }
    }

    private Node root;

    public BST() {
        this.root = null;  // Initialize root to null
    }

    public int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void insert(int value) {
        root = insert(value, root);
    }

    private Node insert(int value, Node node) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.value) {
            node.left = insert(value, node.left);
        } else if (value > node.value) {
            node.right = insert(value, node.right);
        }

        // Update height after insertion
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    public void populate(int[] nums) {
        for (int num : nums) {
            this.insert(num);
        }
    }

    public void populatedSorted(int[] nums) {
        populatedSorted(nums, 0, nums.length);
    }

    private void populatedSorted(int[] nums, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = (start + end) / 2;
        this.insert(nums[mid]);
        populatedSorted(nums, start, mid);
        populatedSorted(nums, mid + 1, end);
    }

    public boolean balanced() {
        return balanced(root);
    }

    private boolean balanced(Node node) {
        if (node == null) {
            return true;
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
    }

    public void display() {
        display(this.root, "Root Node: ");
    }

    private void display(Node node, String details) {
        if (node == null) {
            return;
        }
        System.out.println(details + node.value);
        display(node.left, "Left child of " + node.value + " : ");
        display(node.right, "Right child of " + node.value + " : ");
    }

    public static void main(String[] args) {
        BST tree = new BST();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter numbers to insert into BST (comma-separated): ");
        String input = scanner.nextLine();
        String[] numbers = input.split(",");
        for (String num : numbers) {
            tree.insert(Integer.parseInt(num.trim()));
        }

        System.out.println("\nDisplaying BST:");
        tree.display();

        System.out.println("\nIs the tree balanced? " + tree.balanced());
    }
}
//class AVL {
//
//    public class Node {
//        private int value;
//        private Node left;
//        private Node right;
//        private int height;
//
//        public Node(int value) {
//            this.value = value;
//            this.height = 0;
//        }
//
//        public int getValue() {
//            return value;
//        }
//    }
//
//    private Node root;
//
//    public int height() {
//        return height(root);
//    }
//
//    private int height(Node node) {
//        return (node == null) ? -1 : node.height;
//    }
//
//    public void insert(int value) {
//        root = insert(value, root);
//    }
//
//    private Node insert(int value, Node node) {
//        if (node == null) {
//            return new Node(value);
//        }
//
//        if (value < node.value) {
//            node.left = insert(value, node.left);
//        } else if (value > node.value) {
//            node.right = insert(value, node.right);
//        }
//
//        node.height = Math.max(height(node.left), height(node.right)) + 1;
//        return rotate(node);
//    }
//
//    private Node rotate(Node node) {
//        int balance = height(node.left) - height(node.right);
//
//        if (balance > 1) {
//            if (height(node.left.left) >= height(node.left.right)) {
//                return rightRotate(node);
//            } else {
//                node.left = leftRotate(node.left);
//                return rightRotate(node);
//            }
//        }
//
//        if (balance < -1) {
//            if (height(node.right.right) >= height(node.right.left)) {
//                return leftRotate(node);
//            } else {
//                node.right = rightRotate(node.right);
//                return leftRotate(node);
//            }
//        }
//
//        return node;
//    }
//
//    private Node rightRotate(Node y) {
//        Node x = y.left;
//        Node T2 = x.right;
//
//        x.right = y;
//        y.left = T2;
//
//        y.height = Math.max(height(y.left), height(y.right)) + 1;
//        x.height = Math.max(height(x.left), height(x.right)) + 1;
//
//        return x;
//    }
//
//    private Node leftRotate(Node x) {
//        Node y = x.right;
//        Node T2 = y.left;
//
//        y.left = x;
//        x.right = T2;
//
//        x.height = Math.max(height(x.left), height(x.right)) + 1;
//        y.height = Math.max(height(y.left), height(y.right)) + 1;
//
//        return y;
//    }
//
//    public void populate(int[] nums) {
//        for (int num : nums) {
//            insert(num);
//        }
//    }
//
//    public void populatedSorted(int[] nums) {
//        populatedSorted(nums, 0, nums.length);
//    }
//
//    private void populatedSorted(int[] nums, int start, int end) {
//        if (start >= end) {
//            return;
//        }
//        int mid = (start + end) / 2;
//        insert(nums[mid]);
//        populatedSorted(nums, start, mid);
//        populatedSorted(nums, mid + 1, end);
//    }
//
//    public void display() {
//        display(root, "Root Node: ");
//    }
//
//    private void display(Node node, String details) {
//        if (node == null) {
//            return;
//        }
//        System.out.println(details + node.value);
//        display(node.left, "Left child of " + node.value + " : ");
//        display(node.right, "Right child of " + node.value + " : ");
//    }
//
//    public boolean isEmpty() {
//        return root == null;
//    }
//
//    public boolean balanced() {
//        return balanced(root);
//    }
//
//    private boolean balanced(Node node) {
//        if (node == null) {
//            return true;
//        }
//        return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
//    }
//
//    public static void main(String[] args) {
//        AVL tree = new AVL();
//        int[] values = {10, 20, 30, 40, 50, 25};
//        tree.populate(values);
//        class AVL {
//
//            public class Node {
//                private int value;
//                private Node left;
//                private Node right;
//                private int height;
//
//                public Node(int value) {
//                    this.value = value;
//                    this.height = 0;
//                }
//
//                public int getValue() {
//                    return value;
//                }
//            }
//
//            private Node root;
//
//            public int height() {
//                return height(root);
//            }
//
//            private int height(Node node) {
//                return (node == null) ? -1 : node.height;
//            }
//
//            public void insert(int value) {
//                root = insert(value, root);
//            }
//
//            private Node insert(int value, Node node) {
//                if (node == null) {
//                    return new Node(value);
//                }
//
//                if (value < node.value) {
//                    node.left = insert(value, node.left);
//                } else if (value > node.value) {
//                    node.right = insert(value, node.right);
//                }
//
//                node.height = Math.max(height(node.left), height(node.right)) + 1;
//                return rotate(node);
//            }
//
//            private Node rotate(Node node) {
//                int balance = height(node.left) - height(node.right);
//
//                if (balance > 1) {
//                    if (height(node.left.left) >= height(node.left.right)) {
//                        return rightRotate(node);
//                    } else {
//                        node.left = leftRotate(node.left);
//                        return rightRotate(node);
//                    }
//                }
//
//                if (balance < -1) {
//                    if (height(node.right.right) >= height(node.right.left)) {
//                        return leftRotate(node);
//                    } else {
//                        node.right = rightRotate(node.right);
//                        return leftRotate(node);
//                    }
//                }
//
//                return node;
//            }
//
//            private Node rightRotate(Node y) {
//                Node x = y.left;
//                Node T2 = x.right;
//
//                x.right = y;
//                y.left = T2;
//
//                y.height = Math.max(height(y.left), height(y.right)) + 1;
//                x.height = Math.max(height(x.left), height(x.right)) + 1;
//
//                return x;
//            }
//
//            private Node leftRotate(Node x) {
//                Node y = x.right;
//                Node T2 = y.left;
//
//                y.left = x;
//                x.right = T2;
//
//                x.height = Math.max(height(x.left), height(x.right)) + 1;
//                y.height = Math.max(height(y.left), height(y.right)) + 1;
//
//                return y;
//            }
//
//            public void populate(int[] nums) {
//                for (int num : nums) {
//                    insert(num);
//                }
//            }
//
//            public void populatedSorted(int[] nums) {
//                populatedSorted(nums, 0, nums.length);
//            }
//
//            private void populatedSorted(int[] nums, int start, int end) {
//                if (start >= end) {
//                    return;
//                }
//                int mid = (start + end) / 2;
//                insert(nums[mid]);
//                populatedSorted(nums, start, mid);
//                populatedSorted(nums, mid + 1, end);
//            }
//
//            public void display() {
//                display(root, "Root Node: ");
//            }
//
//            private void display(Node node, String details) {
//                if (node == null) {
//                    return;
//                }
//                System.out.println(details + node.value);
//                display(node.left, "Left child of " + node.value + " : ");
//                display(node.right, "Right child of " + node.value + " : ");
//            }
//
//            public boolean isEmpty() {
//                return root == null;
//            }
//
//            public boolean balanced() {
//                return balanced(root);
//            }
//
//            private boolean balanced(Node node) {
//                if (node == null) {
//                    return true;
//                }
//                return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
//            }
//
//            public static void main(String[] args) {
//                AVL tree = new AVL();
//                int[] values = {10, 20, 30, 40, 50, 25};
//                tree.populate(values);
//                tree.display();
//                System.out.println("Tree is balanced: " + tree.balanced());
//            }
//        }
//        tree.display();
//        System.out.println("Tree is balanced: " + tree.balanced());
//    }
//}
