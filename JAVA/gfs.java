//=============RECURSION=============
//class Recursion {
//    static void fun(int n){
//        if(n==0)
//            return;
//        System.out.println(n);
//        fun(n-1);
//        System.out.println(n);
//    }
//    public static  void main(String args[]){
//        fun(3);
//    }
//}

//class Recursion {
//    static int fun(int n){
//        if(n==1)
//            return 0;
//        else
//            return 1+fun(n/2);
//    }
//    public static  void main(String args[]){
//        int i=fun(16);
//        System.out.println(i);
//    }
//}
////fun(16)=>1+fun(8)=>1+fun(4)=>1+fun(2)=>1+fun(1)
// //4-3-2-1

//// PRINT N TO 1 USING RECURSION
//class Recursion{
//    static void print(int n){
//        if(n==0)
//            return;
//        System.out.println(n);
//        print(n-1);
//     }
//    public static void main(String args[]){
//        print(5);
//    }
//}

//// SUM OF DIGITS USING RECURSION
////print(25)+3=>print(2)+5=>print(0)+2
//class Recursion{
//    static int print(int n){
//        if(n==0)
//            return 0;
//        return (n%10+print(n/10));
//     }
//    public static void main(String args[]){
//        System.out.println(print(111));
//
//    }
//}

/*ROPE CUTTING PROBLEM
GIVE A RODE OF LENGTH N WE HAVE TO CUT INTO MAX AMT OF PIECES SUCH THAT EACH LENGTH IS A OR B OR C
INPUT: N=5 A=2 B=5 C=1
OUTPUT: 5(EACH OR 1)
INPUT: N=23,A=12,B=9 C=11
OUPUT: 2 (12 & 11)
INPUT: N=5,A=4,B=2 C=6
OUPUT: -1(not possible)
*/
//import java.util.*;
//class Recursion {
//    static int rope(int n, int a, int b, int c) {
//        if (n == 0)
//            return 0;
//        if (n < 0)
//            return -1;
//        int resA = rope(n - a, a, b, c);
//        int resB = rope(n - b, a, b, c);
//        int resC = rope(n - c, a, b, c);
//        int res = Math.max(Math.max(resA, resB), resC);
//        if (res == -1)
//            return -1;
//        return res + 1;
//    }
//    public static void main(String args[]) {
//        System.out.println(rope(5, 2, 3, 1));
//    }
//}

//class Permutations {
//
//    // Recursive function to generate all permutations of a given string
//    static void permute(String str, String answer) {
//        // Base case: If the string is empty, print the answer
//        if (str.length() == 0) {
//            System.out.println(answer);
//            return;
//        }
//
//        // Loop through the string and generate permutations
//        for (int i = 0; i < str.length(); i++) {
//            // Choose the current character
//            char ch = str.charAt(i);
//            // Remove the chosen character from the string
//            String ros = str.substring(0, i) + str.substring(i + 1);
//            // Recursive call with the remaining string and the current character added to the answer
//            permute(ros, answer + ch);
//        }
//    }
//
//    public static void main(String[] args) {
//        String str = "ABC";
//        permute(str, "");
//    }
//}

//=========================ARRAYS==========================================
/*Continugoues memory, Type(Fixed, Dynamic) */

//import java.util.ArrayList;
//
//class Array{
//    public static  void main(String args[]){
//        ArrayList<Integer> list=new ArrayList<>();
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        System.out.println(list);
//    }
//}

//==================SORTING=============================

//class Sorting{
//    static void bubbleSort(int arr[],int n){
//        int tem;
//        for(int i=0;i<n-1;i++){
//            for(int j=0;j<n-i-1;j++){
//                if(arr[j]>arr[j+1]){
//                    tem=arr[j];
//                    arr[j]=arr[j+1];
//                    arr[j+1]=tem;
//                }
//            }
//        }
//    }
//    static void selectionSort(int arr[],int n){
//     for(int i=0;i<n-1;i++){
//         int minIdx=i;
//         for(int j=i+1;j<n;j++){
//             if(arr[j]<arr[minIdx]){
//                 minIdx=j;
//             }
//         }
//         int temp=arr[minIdx];
//         arr[minIdx]=arr[i];
//         arr[i]=temp;
//     }
//    }
//    static void insertionSort(int arr[],int n){
//        for(int i=1;i<n;i++){
//            int key=arr[i];
//            int j=i-1;
//            while(j>=0 && arr[j]>key){
//                arr[j+1]=arr[j];
//                j=j-1;
//            }
//            arr[j+1]=key;
//        }
//    }
//    static void mergeSort(int arr[],int l,int m,int r){
//        int n1=m-l+1;
//        int n2=r-m;
//        int L[]=new int[n1];
//        int R[]=new int[n2];
//        for(int i=0;i<n1;i++){
//            L[i]=arr[l+i];
//        }
//        for(int i=0;i<n2;i++){
//            R[i]=arr[m+1+i];
//        }
//        int i=0,j=0;
//        int k=l;
//        while(i<n1 && j<n2){
//            if(L[i]<=R[j]){
//                arr[k]=L[i];
//                i++;
//            }else{
//                arr[k]=R[j];
//                j++;
//            }
//            k++;
//            while(i<n1){
//                arr[k]=L[i];
//                i++;
//                k++;
//            }
//            while(j<n2){
//                arr[k]=R[j];
//                j++;
//                k++;
//            }
//        }
//
//    }
//    static void sort(int arr[], int l, int r)
//    {
//        if (l < r) {
//            int m = l + (r - l) / 2;
//            sort(arr, l, m);
//            sort(arr, m + 1, r);
//            mergeSort(arr, l, m, r);
//        }
//    }
//    static void printArray(int arr[],int n){
//        for(int i=0;i<n;i++){
//            System.out.print(arr[i]+" ");
//        }
//        System.out.println();
//    }
//    public static void main(String args[]){
//        int arr[] = { 64, 34, 25, 12, 22, 11, 90 };
//        int n = arr.length;
//        bubbleSort(arr, n);
//        System.out.println("Sorted array using bubble sort O(n^2): ");
//        printArray(arr, n);
//        selectionSort(arr,n);
//        System.out.println("Sorted array using selection sort O(n^2): ");
//        printArray(arr, n);
//        insertionSort(arr,n);
//        System.out.println("Sorted array using insertion sort O(n^2): ");
//        printArray(arr, n);
//        sort(arr,0,n-1);
//        System.out.println("Sorted array using merge sort O(n log n): ");
//        printArray(arr, n);
//
//    }
//}

//============HASHING=================================================================
////CHAINING
//import java.util.LinkedList;
//
//class HashTable {
//    // A class to represent an entry in the hash table
//    private static class HashNode {
//        String key;
//        int value;
//
//        // Reference to the next node
//        HashNode next;
//
//        // Constructor
//        public HashNode(String key, int value) {
//            this.key = key;
//            this.value = value;
//        }
//    }
//
//    // Size of the hash table
//    private int capacity;
//
//    // Array of linked lists (buckets)
//    private LinkedList<HashNode>[] buckets;
//
//    // Constructor
//    public HashTable(int capacity) {
//        this.capacity = capacity;
//        buckets = new LinkedList[capacity];
//
//        // Initialize each bucket as an empty linked list
//        for (int i = 0; i < capacity; i++) {
//            buckets[i] = new LinkedList<>();
//        }
//    }
//
//    // Hash function to map a key to an index
//    private int getBucketIndex(String key) {
//        int hashCode = key.hashCode();
//        return Math.abs(hashCode % capacity);
//    }
//
//    // Insert a key-value pair into the hash table
//    public void put(String key, int value) {
//        int bucketIndex = getBucketIndex(key);
//        LinkedList<HashNode> bucket = buckets[bucketIndex];
//
//        // Check if the key already exists
//        for (HashNode node : bucket) {
//            if (node.key.equals(key)) {
//                node.value = value;  // Update the value
//                return;
//            }
//        }
//
//        // If the key does not exist, create a new node and add it to the bucket
//        HashNode newNode = new HashNode(key, value);
//        bucket.add(newNode);
//    }
//
//    // Retrieve the value associated with a key
//    public Integer get(String key) {
//        int bucketIndex = getBucketIndex(key);
//        LinkedList<HashNode> bucket = buckets[bucketIndex];
//
//        // Search for the key in the bucket
//        for (HashNode node : bucket) {
//            if (node.key.equals(key)) {
//                return node.value;  // Return the value if the key is found
//            }
//        }
//
//        return null;  // Return null if the key is not found
//    }
//
//    // Remove a key-value pair from the hash table
//    public void remove(String key) {
//        int bucketIndex = getBucketIndex(key);
//        LinkedList<HashNode> bucket = buckets[bucketIndex];
//
//        // Search for the key in the bucket
//        HashNode toRemove = null;
//        for (HashNode node : bucket) {
//            if (node.key.equals(key)) {
//                toRemove = node;
//                break;
//            }
//        }
//
//        if (toRemove != null) {
//            bucket.remove(toRemove);  // Remove the node if the key is found
//        }
//    }
//
//    // Main method for testing
//    public static void main(String[] args) {
//        HashTable hashTable = new HashTable(10);
//
//        hashTable.put("key1", 1);
//        hashTable.put("key2", 2);
//        hashTable.put("key3", 3);
//
//        System.out.println(hashTable.get("key1")); // Output: 1
//        System.out.println(hashTable.get("key2")); // Output: 2
//        System.out.println(hashTable.get("key3")); // Output: 3
//
//        hashTable.remove("key2");
//
//        System.out.println(hashTable.get("key2")); // Output: null
//    }
//}
//import java.util.HashSet;
//class HashSetExample{
//    public static void main(String args[]){
//        HashSet<String> set=new HashSet<>();
//        set.add("Apple");
//        set.add("Banana");
//        set.add("Cherry");
//        set.add("Date");
//        System.out.println("HashSet: " + set);
//        boolean containsApple = set.contains("Apple");
//        System.out.println("Contains 'Apple': " + containsApple);
//        set.remove("Date");
//        System.out.println("After removing 'Date': " + set);
//        System.out.println("Iterating through HashSet:");
//        for (String fruit : set) {
//            System.out.println(fruit);
//        }
//    boolean isEmpty = set.isEmpty();
//        System.out.println("Is the HashSet empty? " + isEmpty);
//    int size = set.size();
//        System.out.println("Size of the HashSet: " + size);
//        set.clear();
//        System.out.println("After clearing the HashSet: " + set);
//    int newSize = set.size();
//        System.out.println("Size of the HashSet after clearing: " + newSize);
//}
//
//}

//import java.util.HashMap;
//import java.util.Map;
//
//class HashMapExample {
//    public static void main(String[] args) {
//        // Creating a HashMap
//        HashMap<String, Integer> map = new HashMap<>();
//
//        // Adding key-value pairs to the HashMap
//        map.put("Apple", 10);
//        map.put("Banana", 20);
//        map.put("Cherry", 30);
//        map.put("Date", 40);
//        System.out.println("HashMap: " + map);
//
//        // Accessing a value using its key
//        int appleValue = map.get("Apple");
//        System.out.println("Value for 'Apple': " + appleValue);
//
//        // Checking if the HashMap contains a specific key
//        boolean containsApple = map.containsKey("Apple");
//        System.out.println("Contains key 'Apple': " + containsApple);
//
//        // Checking if the HashMap contains a specific value
//        boolean containsValue20 = map.containsValue(20);
//        System.out.println("Contains value 20: " + containsValue20);
//
//        // Removing a key-value pair from the HashMap
//        map.remove("Date");
//        System.out.println("After removing 'Date': " + map);
//
//        // Iterating through the HashMap
//        System.out.println("Iterating through HashMap:");
//        for (Map.Entry<String, Integer> entry : map.entrySet()) {
//            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
//        }
//
//        // Getting the size of the HashMap
//        int size = map.size();
//        System.out.println("Size of the HashMap: " + size);
//
//        // Checking if the HashMap is empty
//        boolean isEmpty = map.isEmpty();
//        System.out.println("Is the HashMap empty? " + isEmpty);
//
//        // Clearing all key-value pairs from the HashMap
//        map.clear();
//        System.out.println("After clearing the HashMap: " + map);
//
//        // Checking the size of the HashMap after clearing
//        int newSize = map.size();
//        System.out.println("Size of the HashMap after clearing: " + newSize);
//    }
//}

////COUNT OF DISTINCT ELements
//
//import java.util.Scanner;
//
//class Main {
//    static void distinct(int arr[], int n) {
//        int k = 0;
//        for (int i = 0; i < n; i++) {
//            boolean flag = false;
//            for (int j = 0; j < i; j++) {  // Fixed the increment of j instead of i
//                if (arr[j] == arr[i]) {
//                    flag = true;
//                    break;  // If a duplicate is found, no need to check further
//                }
//            }
//            if (!flag) {
//                k++;
//            }
//        }
//        System.out.println(k);
//    }
//
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int arr[] = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        distinct(arr, n);
//    }
//}
//import java.util.HashSet;
//import java.util.Scanner;
//
//class Main {
//    static void distinct(int arr[], int n) {
//        HashSet<Integer> set = new HashSet<>();
//        for (int i = 0; i < n; i++) {
//            set.add(arr[i]);
//        }
//        System.out.println(set.size());
//    }
//
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int arr[] = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        distinct(arr, n);
//    }
//}
//===================LINKEDLIST===========================

//CREATING A LINKEDLIST AND PRINTING ITS ELEMENTS
//class Node{
//    int data;
//    Node next;
//    Node(int v) {
//        data = v;
//        next = null;
//    }
//}
//class LinkedList{
//    static void printlist(Node head){
//        Node current=head;
//        while(current!=null){
//            System.out.println(current.data);
//            current=current.next;
//        }
//    }
//    public static void main(String args[]){
//        Node a=new Node(10);
//        a.next=new Node(20);
//        a.next.next=new Node(30);
//        printlist(a);
//    }
//}


//class Node {
//    int data;
//    Node next;
//
//    Node(int v) {
//        data = v;
//        next = null;
//    }
//}
//
//class LinkedList {
//    static void printList(Node head) {
//        Node current = head;
//        while (current != null) {
//            System.out.println(current.data);
//            current = current.next;
//        }
//    }
//
//    public static void main(String args[]) {
//        // Creating initial linked list
//        Node a = new Node(10);
//        a.next = new Node(20);
//        a.next.next = new Node(30);
//        System.out.println("Initial list:");
//        printList(a);
//
//        // Adding a new node at the beginning
//        Node temp = new Node(5);
//        temp.next = a;
//        a = temp;
//        System.out.println("After adding 5 at the beginning:");
//        printList(a);
//
//        // Adding a new node at the end
//        Node newnode = new Node(40);
//        Node current = a;
//        while (current.next != null) {
//            current = current.next;
//        }
//        current.next = newnode;
//        System.out.println("After adding 40 at the end:");
//        printList(a);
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
//class Node {
//    int data;
//    Node next;
//
//    Node(int v) {
//        data = v;
//        next = null;
//    }
//}
//
//class LinkedList {
//    Node head;
//
//    // Function to insert a node at the beginning
//    void insertAtFirst(int data) {
//        Node newNode = new Node(data);
//        newNode.next = head;
//        head = newNode;
//        System.out.println("After inserting " + data + " at the beginning:");
//        printList();
//    }
//
//    // Function to insert a node at the end
//    void insertAtLast(int data) {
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
//        System.out.println("After inserting " + data + " at the end:");
//        printList();
//    }
//
//    // Function to delete a node from the beginning
//    void deleteFromFirst() {
//        if (head == null) {
//            System.out.println("List is empty, nothing to delete.");
//        } else {
//            head = head.next;
//            System.out.println("After deleting from the beginning:");
//        }
//        printList();
//    }
//
//    // Function to delete a node from the end
//    void deleteFromLast() {
//        if (head == null) {
//            System.out.println("List is empty, nothing to delete.");
//        } else if (head.next == null) {
//            head = null;
//        } else {
//            Node current = head;
//            while (current.next.next != null) {
//                current = current.next;
//            }
//            current.next = null;
//        }
//        System.out.println("After deleting from the end:");
//        printList();
//    }
//
//    // Function to insert a node at a given position
//    void insertAtPosition(int data, int position) {
//        Node newNode = new Node(data);
//        if (position == 1) {
//            newNode.next = head;
//            head = newNode;
//        } else {
//            Node current = head;
//            for (int i = 1; i < position - 1 && current != null; i++) {
//                current = current.next;
//            }
//            if (current != null) {
//                newNode.next = current.next;
//                current.next = newNode;
//            } else {
//                System.out.println("Position out of bounds");
//                return;
//            }
//        }
//        System.out.println("After inserting " + data + " at position " + position + ":");
//        printList();
//    }
//
//    // Function to delete a node from a given position
//    void deleteFromPosition(int position) {
//        if (head == null) {
//            System.out.println("List is empty, nothing to delete.");
//        } else if (position == 1) {
//            head = head.next;
//        } else {
//            Node current = head;
//            for (int i = 1; i < position - 1 && current.next != null; i++) {
//                current = current.next;
//            }
//            if (current.next != null) {
//                current.next = current.next.next;
//            } else {
//                System.out.println("Position out of bounds");
//                return;
//            }
//        }
//        System.out.println("After deleting from position " + position + ":");
//        printList();
//    }
//
//    // Function to print the linked list
//    void printList() {
//        Node current = head;
//        if (current == null) {
//            System.out.println("List is empty.");
//            return;
//        }
//        while (current != null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//        System.out.println();
//    }
//
//    public static void main(String args[]) {
//        LinkedList list = new LinkedList();
//
//        list.insertAtFirst(10);
//        list.insertAtLast(20);
//        list.insertAtLast(30);
//        list.insertAtPosition(15, 2);
//        list.insertAtPosition(5, 1);
//        list.deleteFromFirst();
//        list.deleteFromLast();
//        list.deleteFromPosition(2);
//    }
//}

//class DoublyNode{
//    int data;
//    DoublyNode prev;
//    DoublyNode next;
//    DoublyNode(int v){
//        data=v;
//        prev=next=null;
//    }
//}
//class DLinkedList{
//    DoublyNode head;
//    void insertAtFirst(int data) {
//        DoublyNode newNode = new DoublyNode(data);
//        if (head != null) {
//            head.prev = newNode;
//        }
//        newNode.next = head;
//        head = newNode;
//        System.out.println("After inserting " + data + " at the beginning:");
//        printList();
//    }
//
//    // Function to insert a node at the end
//    void insertAtLast(int data) {
//        DoublyNode newNode = new DoublyNode(data);
//        if (head == null) {
//            head = newNode;
//        } else {
//            DoublyNode current = head;
//            while (current.next != null) {
//                current = current.next;
//            }
//            current.next = newNode;
//            newNode.prev = current;
//        }
//        System.out.println("After inserting " + data + " at the end:");
//        printList();
//    }
//
//    // Function to delete a node from the beginning
//    void deleteFromFirst() {
//        if (head == null) {
//            System.out.println("List is empty, nothing to delete.");
//        } else {
//            head = head.next;
//            if (head != null) {
//                head.prev = null;
//            }
//            System.out.println("After deleting from the beginning:");
//        }
//        printList();
//    }
//
//    // Function to delete a node from the end
//    void deleteFromLast() {
//        if (head == null) {
//            System.out.println("List is empty, nothing to delete.");
//        } else if (head.next == null) {
//            head = null;
//        } else {
//            DoublyNode current = head;
//            while (current.next != null) {
//                current = current.next;
//            }
//            current.prev.next = null;
//        }
//        System.out.println("After deleting from the end:");
//        printList();
//    }
//
//    // Function to insert a node at a given position
//    void insertAtPosition(int data, int position) {
//        if (position <= 0) {
//            System.out.println("Position out of bounds");
//            return;
//        }
//        DoublyNode newNode = new DoublyNode(data);
//        if (position == 1) {
//            newNode.next = head;
//            if (head != null) {
//                head.prev = newNode;
//            }
//            head = newNode;
//        } else {
//            DoublyNode current = head;
//            for (int i = 1; i < position - 1 && current != null; i++) {
//                current = current.next;
//            }
//            if (current != null) {
//                newNode.next = current.next;
//                newNode.prev = current;
//                if (current.next != null) {
//                    current.next.prev = newNode;
//                }
//                current.next = newNode;
//            } else {
//                System.out.println("Position out of bounds");
//                return;
//            }
//        }
//        System.out.println("After inserting " + data + " at position " + position + ":");
//        printList();
//    }
//
//    // Function to delete a node from a given position
//    void deleteFromPosition(int position) {
//        if (position <= 0 || head == null) {
//            System.out.println("Position out of bounds or list is empty, nothing to delete.");
//            return;
//        }
//        if (position == 1) {
//            head = head.next;
//            if (head != null) {
//                head.prev = null;
//            }
//        } else {
//            DoublyNode current = head;
//            for (int i = 1; i < position && current != null; i++) {
//                current = current.next;
//            }
//            if (current != null) {
//                if (current.prev != null) {
//                    current.prev.next = current.next;
//                }
//                if (current.next != null) {
//                    current.next.prev = current.prev;
//                }
//            } else {
//                System.out.println("Position out of bounds");
//                return;
//            }
//        }
//        System.out.println("After deleting from position " + position + ":");
//        printList();
//    }
//
//    // Function to print the doubly linked list
//    void printList() {
//        DoublyNode current = head;
//        if (current == null) {
//            System.out.println("List is empty.");
//            return;
//        }
//        while (current != null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//        System.out.println();
//    }
//
//    public static void main(String args[]) {
//        DLinkedList list = new DLinkedList();
//        list.insertAtFirst(10);
//        list.insertAtLast(20);
//        list.insertAtLast(30);
//        list.insertAtPosition(15, 2);
//        list.insertAtPosition(5, 1);
//        list.deleteFromFirst();
//        list.deleteFromLast();
//        list.deleteFromPosition(2);
//    }
//}

////================STACK=================
//class Stack {
//    int arr[];
//    int cap;
//    int top;
//
//    Stack(int c) {
//        top = -1;
//        cap = c;
//        arr = new int[cap];
//    }
//    void push(int x) {
//        if (top == cap - 1) {
//            System.out.println("Stack is full.");
//            return;
//        }
//        top++;
//        arr[top] = x;
//    }
//
//    int pop() {
//        if (top == -1) {
//            System.out.println("Stack is empty.");
//            return -1; // or some other error value
//        }
//        return arr[top--];
//    }
//
//    int size() {
//        return top + 1;
//    }
//
//    int peek() {
//        if (top == -1) {
//            System.out.println("Stack is empty.");
//            return -1; // or some other error value
//        }
//        return arr[top];
//    }
//
//    void printStack() {
//        if (top == -1) {
//            System.out.println("Stack is empty.");
//            return;
//        }
//        for (int i = 0; i <= top; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
//    }
//
//    public static void main(String args[]) {
//        Stack s = new Stack(5);
//        s.push(10);
//        s.push(20);
//        System.out.println("Popped element: " + s.pop());
//        s.push(30);
//        s.printStack();
//    }
//}

//class Stack {
//    private Node top;
//    private int size;
//
//    // Node class to represent each element in the stack
//    private class Node {
//        int data;
//        Node next;
//
//        Node(int data) {
//            this.data = data;
//            this.next = null;
//        }
//    }
//
//    Stack() {
//        top = null;
//        size = 0;
//    }
//
//    void push(int x) {
//        Node newNode = new Node(x);
//        newNode.next = top;
//        top = newNode;
//        size++;
//    }
//
//    int pop() {
//        if (top == null) {
//            System.out.println("Stack is empty.");
//            return -1; // or some other error value
//        }
//        int res = top.data;
//        top = top.next;
//        size--;
//        return res;
//    }
//
//    int size() {
//        return size;
//    }
//
//    int peek() {
//        if (top == null) {
//            System.out.println("Stack is empty.");
//            return -1; // or some other error value
//        }
//        return top.data;
//    }
//
//    void printStack() {
//        if (top == null) {
//            System.out.println("Stack is empty.");
//            return;
//        }
//        Node current = top;
//        while (current != null) {
//            System.out.print(current.data + " ");
//            current = current.next;
//        }
//        System.out.println();
//    }
//
//    public static void main(String args[]) {
//        Stack s = new Stack();
//        s.push(10);
//        s.push(20);
//        System.out.println("Popped element: " + s.pop());
//        s.push(30);
//        s.printStack();
//    }
//}

//======================TREE==================================
//import java.util.*;
//class Node{
//    int data;
//    Node left;
//    Node right;
//    Node(int v){
//        data=v;
//        left=right=null;
//    }
//}
//class Tree{
//    static void printInorder(Node node){
//        if(node==null)
//            return;
//        printInorder(node.left);
//        System.out.print(node.data);
//        printInorder(node.right);
//    }
//    static void printPreorder(Node node){
//        if(node==null)
//            return;
//        System.out.print(node.data);
//        printPreorder(node.left);
//        printPreorder(node.right);
//    }
//    static void printPostorder(Node node){
//        if(node==null)
//            return;
//        printPostorder(node.left);
//        printPostorder(node.right);
//        System.out.print(node.data);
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