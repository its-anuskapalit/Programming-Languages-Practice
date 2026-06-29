//class Node{
//    int data;
//    Node next;
//    Node(int data){
//        this.data=data;
//        this.next=null;
//    }
//}
//class Stack {
//    Node head;
//
//    Stack() {
//        this.head = null;
//    }
//
//    boolean isEmpty()
//
//    {
//        return head == null;
//    }
//    void push(int newd){
//        Node new_node=new Node(newd);
//        if(new_node==null){
//            System.out.println("\nStack Overflow");
//            return;
//        }
//        new_node.next=head;
//        head=new_node;
//    }
//    void pop() {
//
//        // Check for stack underflow
//        if (isEmpty()) {
//            System.out.println("\nStack Underflow");
//            return;
//        }
//        else {
//
//            // Assign the current top to a temporary
//            // variable
//            Node temp = head;
//
//            // Update the top to the next node
//            head = head.next;
//
//            // Deallocate the memory of the old top node
//            temp = null;
//        }
//    }
//    int peek() {
//
//        // If stack is not empty, return the top element
//        if (!isEmpty())
//            return head.data;
//        else {
//            System.out.println("\nStack is empty");
//            return Integer.MIN_VALUE;
//        }
//    }
//}
//public class stack {
//    public static void main(String[] args)
//    {
//        // Creating a stack
//        Stack st = new Stack();
//
//        // Push elements onto the stack
//        st.push(11);
//        st.push(22);
//        st.push(33);
//        st.push(44);
//
//        // Print top element of the stack
//        System.out.println("Top element is " + st.peek());
//
//        // removing two elemements from the top
//        System.out.println("Removing two elements...");
//        st.pop();
//        st.pop();
//
//        // Print top element of the stack
//        System.out.println("Top element is " + st.peek());
//    }
//}

//import java.util.Stack;
//class stack {
//    public static void main(String args[]) {
//        Stack<Integer> st = new Stack<>();
//        st.push(34);
//        st.push(44);
//        st.push(56);
//        st.push(50);
//        st.push(45);
//        st.push(18);
//        System.out.println(st.pop());
//    }
//}

//import java.util.ArrayDeque;
//import java.util.Deque;
//import java.util.LinkedList;
//import java.util.Queue;
//class stack{
//    public static void main(String args[]) {
////        Queue<Integer> que = new LinkedList<>();
////        que.add(3);
////        que.add(42);
////        que.add(49);
////        que.add(15);
////        que.add(5);
////        System.out.println(que.peek());
////        que.remove();
////        que.remove();
////        System.out.println(que);
//
//        Deque<Integer> deque= new ArrayDeque<>();
//        deque.add(89);
//        deque.addLast(56);
//        deque.addFirst(89);
//
//
//
//    }
//
//}


