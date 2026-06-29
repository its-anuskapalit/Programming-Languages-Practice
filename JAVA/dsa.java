////-------------Sorting-------------------------
////-----------------------------------Bubble Sort(comparing adjacent element)---------------------------------------
////exchanging or sinking sort
//class BubbleSort {
//    public static void main(String[] args) {
//        int[] array = {64, 34, 25, 12, 22, 11, 90};
//
//        System.out.println("Unsorted array:");
//        for (int element : array) {
//            System.out.print(element + " ");
//        }
//        int n = array.length;
//
//        // Bubble Sort algorithm
//        for (int i = 0; i < n - 1; i++) {
//            // Last i elements are already in place
//            for (int j = 0; j < n - 1 - i; j++) {
//                if (array[j] > array[j + 1]) {
//                    // Swap array[j] and array[j + 1]
//                    int temp = array[j];
//                    array[j] = array[j + 1];
//                    array[j + 1] = temp;
//                }
//            }
//        }
//        System.out.println("\nSorted array:");
//        for (int element : array) {
//            System.out.print(element + " ");
//        }
//    }
//}
//
////-------------------------------------------------------------------------------------------------------------------------------------------------------
////--------------------Selection sort(select element and put in its correct position) --------------------------------
////O(n^2)
//class SelectionSort {
//    public static void main(String[] args) {
//        int[] array = {64, 25, 12, 22, 11};
//        System.out.println("Unsorted array:");
//        for (int element : array) {
//            System.out.print(element + " ");
//        }
//        int n = array.length;
//        // One by one move the boundary of the unsorted subarray
//        for (int i = 0; i < n - 1; i++) {
//            // Find the minimum element in the unsorted array
//            int minIndex = i;
//            for (int j = i + 1; j < n; j++) {
//                if (array[j] < array[minIndex]) {
//                    minIndex = j;
//                }
//            }
//            // Swap the found minimum element with the first element of the unsorted subarray
//            int temp = array[minIndex];
//            array[minIndex] = array[i];
//            array[i] = temp;
//        }
//        System.out.println("\nSorted array:");
//        for (int element : array) {
//            System.out.print(element + " ");
//        }
//    }
//}

////----------------------Insertion Sort----------------------------
////put that index element at the correct index of LHS
//// Java program for implementation of Insertion Sort
//class InsertionSort {
//    /*Function to sort array using insertion sort*/
//    void sort(int arr[])
//    {
//        int n = arr.length;
//        for (int i = 1; i < n; ++i) {
//            int key = arr[i];
//            int j = i - 1;
//
//            /* Move elements of arr[0..i-1], that are
//               greater than key, to one position ahead
//               of their current position */
//            while (j >= 0 && arr[j] > key) {
//                arr[j + 1] = arr[j];
//                j = j - 1;
//            }
//            arr[j + 1] = key;
//        }
//    }
//
//    /* A utility function to print array of size n*/
//    static void printArray(int arr[])
//    {
//        int n = arr.length;
//        for (int i = 0; i < n; ++i)
//            System.out.print(arr[i] + " ");
//
//        System.out.println();
//    }
//
//    // Driver method
//    public static void main(String args[])
//    {
//        int arr[] = { 12, 11, 13, 5, 6 };
//
//        InsertionSort ob = new InsertionSort();
//        ob.sort(arr);
//
//        printArray(arr);
//    }
//};

//=========================LinkedIn List===================
//class Node{
//    int data;
//    Node next;
//    Node(int data){
//        this.data=data;
//        this.next=null;
//    }
//}
//class Linkedlist{
//    public static void main(String args[]){
//        Node head=new Node(10);
//        Node head1=new Node(20);
//        Node head2=new Node(30);
//        head.next=head1;
//        head1.next=head2;
//        //PRINTING THE LIST
//        Node current=head;
//        while(current!=null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//    }
//}
//class Node {
//    int data;
//    Node next;
//
//    Node(int data) {
//        this.data = data;
//        this.next = null;
//    }
//}
//
//class Dsa {
//    public static void main(String args[]) {
//        // Initial nodes
//        Node head = new Node(10);
//        head.next = new Node(20);
//        head.next.next = new Node(30);
//
//        // Insertion at beginning
//        Node temp = new Node(5);
//        temp.next = head;
//        head = temp;
//
//        // Traversal and printing the linked list
//        Node current = head;
//        while (current != null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//        System.out.println();
//
//        // Insertion at end
//        Node newNode = new Node(40);
//        current = head;
//        while (current.next != null) {
//            current = current.next;
//        }
//        current.next = newNode;
//
//        // Traversal and printing the linked list again
//        current = head;
//        while (current != null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//    }
//}
//class Node {
//    int data;
//    Node next;
//
//    Node(int data) {
//        this.data = data;
//        this.next = null;
//    }
//}
//
//class Dsa {
//    Node head;
//
//    // Method to insert a node at the beginning
//    public void insertAtBeginning(int data) {
//        Node newNode = new Node(data);
//        newNode.next = head;
//        head = newNode;
//    }
//
//    // Method to insert a node at the end
//    public void insertAtEnd(int data) {
//        Node newNode = new Node(data);
//        if (head == null) {
//            head = newNode;
//        } else {
//            Node current = head;
//            while (current.next != null) {
//                current = current.next;
//            }
//            current.next = newNode;
//        }
//    }
//
//    // Method to delete a node from the beginning
//    public void deleteFromBeginning() {
//        if (head != null) {
//            head = head.next;
//        }
//    }
//
//    // Method to delete a node from the end
//    public void deleteFromEnd() {
//        if (head == null) {
//            return;
//        } else if (head.next == null) {
//            head = null;
//        } else {
//            Node current = head;
//            while (current.next.next != null) {
//                current = current.next;
//            }
//            current.next = null;
//        }
//    }
//
//    // Method to traverse and print the linked list
//    public void printList() {
//        Node current = head;
//        while (current != null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//        System.out.println();
//    }
//
//    public static void main(String args[]) {
//        Dsa list = new Dsa();
//
//        // Create initial nodes
//        list.insertAtEnd(10);
//        list.insertAtEnd(20);
//        list.insertAtEnd(30);
//
//        // Print the initial list
//        System.out.println("Initial linked list:");
//        list.printList();
//
//        // Insert element at the beginning
//        list.insertAtBeginning(5);
//        System.out.println("After inserting 5 at the beginning:");
//        list.printList();
//
//        // Insert element at the end
//        list.insertAtEnd(40);
//        System.out.println("After inserting 40 at the end:");
//        list.printList();
//
//        // Delete element from the beginning
//        list.deleteFromBeginning();
//        System.out.println("After deleting from the beginning:");
//        list.printList();
//
//        // Delete element from the end
//        list.deleteFromEnd();
//        System.out.println("After deleting from the end:");
//        list.printList();
//    }
//}

//class DoublyLinkedList {
//
//    // Node class
//    static class Node {
//        int data;
//        Node next;
//        Node prev;
//
//        Node(int data) {
//            this.data = data;
//            this.next = null;
//            this.prev = null;
//        }
//    }
//
//    Node head = null;  // Head of the list
//    Node tail = null;  // Tail of the list
//
//    // Method to insert a node at the beginning
//    public void insertAtBeginning(int data) {
//        Node newNode = new Node(data);
//
//        if (head == null) {
//            head = newNode;
//            tail = newNode;
//        } else {
//            newNode.next = head;
//            head.prev = newNode;
//            head = newNode;
//        }
//    }
//
//    // Method to insert a node at the end
//    public void insertAtEnd(int data) {
//        Node newNode = new Node(data);
//
//        if (tail == null) {
//            head = newNode;
//            tail = newNode;
//        } else {
//            tail.next = newNode;
//            newNode.prev = tail;
//            tail = newNode;
//        }
//    }
//
//    // Method to display the list
//    public void display() {
//        Node current = head;
//
//        if (head == null) {
//            System.out.println("List is empty");
//            return;
//        }
//
//        System.out.println("Nodes of the doubly linked list:");
//        while (current != null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//        System.out.println();
//    }
//
//    public static void main(String[] args) {
//        DoublyLinkedList dll = new DoublyLinkedList();
//        // Insert elements at the beginning
//        dll.insertAtBeginning(10);
//        dll.insertAtBeginning(20);
//        dll.insertAtBeginning(30);
//        // Insert elements at the end
//        dll.insertAtEnd(40);
//        dll.insertAtEnd(50);
//        // Display the list
//        dll.display();
//    }
//}

import java.nio.file.FileSystemNotFoundException;
import java.util.*;
//class Node{
//    int data;
//    Node left;
//    Node right;
//    Node(int v){
//        data=v;
//        left=right=null;
//    }
//}
//class dsa{
//    static void printInorder(Node node){
//    if(node==null)
//        return;
//    printInorder(node.left);
//    System.out.print(node.data+" ");
//    printInorder(node.right);
//    }
//    static void printPreorder(Node node){
//        if(node==null)
//            return;
//        System.out.print(node.data+" ");
//        printPreorder(node.left);
//        printPreorder(node.right);
//    }
//    static void printPostorder(Node node){
//        if(node==null)
//            return;
//        printPostorder(node.left);
//        printPostorder(node.right);
//        System.out.print(node.data+" ");
//    }
//    public static void main(String args[]){
//        Node root=new Node(1);
//        root.left=new Node(2);
//        root.right=new Node(3);
//        root.left.left=new Node(4);
//        root.left.right=new Node(5);
//        root.right.right=new Node(6);
//        System.out.println("Inorder traversal of binary tree is: ");
//        printInorder(root);
//        System.out.println("\nPreorder traversal of binary tree is: ");
//        printPreorder(root);
//        System.out.println("\nPostorder traversal of binary tree is: ");
//        printPostorder(root);
//    }
//}

//import java.util.*;
//class Node{
//    Node left;
//    Node right;
//    int data;
//    Node(int v){
//        data=v;
//        left=right=null;
//    }
//}
//class dsa {
//    static void printInorder(Node node) {
//        if (node == null)
//            return;
//        printInorder(node.left);
//        System.out.println(node.data + " ");
//        printInorder(node.right);
//    }
//
//    static void printPreorder(Node node) {
//        if (node == null)
//            return;
//        System.out.print(node.data + " ");
//        printPreorder(node.left);
//        printPreorder(node.right);
//    }
//
//    static void printPostorder(Node node) {
//        if (node == null)
//            return;
//        printPostorder(node.left);
//        printPostorder(node.right);
//        System.out.print(node.data + " ");
//    }
//
//    static Node createTree(Scanner sc) {
//        System.out.println("Enter node value(-1 for null): ");
//        int value = sc.nextInt();
//        if (value == -1) {
//            return null;
//        }
//        Node node = new Node(value);
//        System.out.println("Enter left child of " + value);
//        node.left = createTree(sc);
//        System.out.println("Enter right child of " + value);
//        node.right = createTree(sc);
//        return node;
//    }
//
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Create the root of the tree:");
//        Node root = createTree(sc);
//        System.out.println("Inorder traversal of binary tree is: ");
//        printInorder(root);
//        System.out.println("\nPreorder traversal of binary tree is: ");
//        printPreorder(root);
//        System.out.println("\nPostorder traversal of binary tree is: ");
//        printPostorder(root);
//        sc.close();
//    }
//}

//class Node{
//    Node left;
//    Node right;
//    int data;
//    Node(int v) {
//        left = right = null;
//        data = v;
//    }
//}
//class dsa {
//    static Node create(Scanner sc) {
//        System.out.println("Enter the value of node(-1 for null):");
//        int value = sc.nextInt();
//        if (value == -1) {
//            return null;
//        }
//        Node node = new Node(value);
//        System.out.println("Enter left child of " + value);
//        node.left = create(sc);
//        System.out.println("Enter right child of " + value);
//        node.right = create(sc);
//        return node;
//    }
//    static void printInorder(Node node) {
//        if (node == null)
//            return;
//        printInorder(node.left);
//        System.out.print(node.data + " ");
//        printInorder(node.right);
//    }
//
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Create the root of the tree:");
//        Node root = create(sc);
//        System.out.println("Inorder traversal of binary tree is: ");
//        printInorder(root);
//    }
//}

////HEIGHT OF BINARY TREE
//import java.util.*;
//class Node{
//    Node left,right;
//    int data;
//    Node(int v){
//        data=v;
//        left=right=null;
//    }
//}
//class dsa{
//static Node create(Scanner sc){
//    int value=sc.nextInt();
//    if(value==-1){
//        return null;
//    }
//    Node node=new Node(value);
//    System.out.println("Enter left child of "+value);
//    node.left=create(sc);
//    System.out.println("Enter right child of "+value);
//    node.right=create(sc);
//    return node;
//
//}
//static int height(Node node){
//    if(node==null){
//        return 0;
//    }else{
//        int leftheight=(height((node.left)));
//        int righttheight=(height((node.right)));
//        return Math.max(leftheight,righttheight)+1;
//    }
//}
//public static void main(String args[]){
//    Scanner sc=new Scanner(System.in);
//    Node root=create(sc);
//    System.out.println("The height of the binary tree is: " + height(root));
//
//}
//}

//PRINTING K_DIST NODE
//class Node {
//    int data;
//    Node left, right;
//
//    Node(int item) {
//        data = item;
//        left = right = null;
//    }
//}
//
//class BinaryTree {
//    Node root;
//
//    // Method to print all nodes at distance k from the root
//    void printNodesAtDistanceK(Node node, int k) {
//        if (node == null) {
//            return;
//        }
//        if (k == 0) {
//            System.out.print(node.data + " ");
//            return;
//        }
//        printNodesAtDistanceK(node.left, k - 1);
//        printNodesAtDistanceK(node.right, k - 1);
//    }
//
//    public static void main(String args[]) {
//        BinaryTree tree = new BinaryTree();
//
//        // Constructing the binary tree
//        tree.root = new Node(1);
//        tree.root.left = new Node(2);
//        tree.root.right = new Node(3);
//        tree.root.left.left = new Node(4);
//        tree.root.left.right = new Node(5);
//        tree.root.right.left = new Node(6);
//        tree.root.right.right = new Node(7);
//
//        int k = 2;
//        System.out.println("Nodes at distance " + k + " from the root:");
//        tree.printNodesAtDistanceK(tree.root, k);
//    }
//}
//import java.util.*;
//class Node{
//    Node left,right;
//    int data;
//    Node(int v){
//        data=v;
//        left=right=null;
//    }
//}
//class dsa{
//    static Node create(Scanner sc){
//        int value=sc.nextInt();
//        if(value == -1) {
//            return null;
//        }
//        Node node=new Node(value);
//        System.out.println("Enter left child of " + value);
//        node.left = create(sc);
//        System.out.println("Enter right child of " + value);
//        node.right = create(sc);
//        return node;
//    }
//    static int findheight(Node node){
//        if(node==null){
//            return 0;
//
//        }else{
//            return Math.max(findheight(node.left),findheight(node.right))+1;
//        }
//    }
//    static void printGivenLevel(Node node,int level){
//        if(node==null){
//            return;
//        }
//        if(level==1){
//            System.out.print(node.data + " ");
//        }else if(level>1){
//            printGivenLevel(node.left,level-1);
//            printGivenLevel(node.right,level-1);
//        }
//    }
//    static void printLevelOrder(Node node){
//        int h=findheight(node);
//        for(int i=1;i<=h;i++){
//            printGivenLevel(node,i);
//        }
//    }
//    public static void main(String args[]){
//        Scanner sc=new Scanner(System.in);
//        Node root=create(sc);
//        printLevelOrder(root);
//    }
//    }

//========================BST
//import java.util.*;
//class Node{
//    Node left;
//    Node right;
//    int data;
//    Node(int x){
//        data=x;
//        left=right=null;
//    }
//}
//class BST{
//    Node root;
//    Node insert(Node node,int data){
//        if(node==null){
//            node=new Node(data);
//            return node;
//        }
//        if(data< node.data){
//            node.left=insert(node.left,data);
//        }else if(data> node.data){
//            node.right=insert(node.right,data);
//        }
//        return node;
//    }
//    boolean search(Node node,int data){
//        if(node==null){
//            return false;
//        }
//        if(data==node.data){
//            return  true;
//        }
//        if(data< node.data){
//            return search(node.left,data);
//        }
//        return search(node.right,data);
//    }
//}
