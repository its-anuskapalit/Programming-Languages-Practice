//#include <iostream>
//
//// Define a Node structure for the linked list
//struct Node {
//    int data;
//    Node* next;
//
//    Node(int value) : data(value), next(nullptr) {}
//};
//
//// Define a LinkedList class
//class LinkedList {
//private:
//    Node* head;
//
//public:
//    LinkedList() : head(nullptr) {}
//
//    // Function to insert a new node at the end of the linked list
//    void append(int value) {
//        Node* newNode = new Node(value);
//        if (head == nullptr) {
//            head = newNode;
//            return;
//        }
//
//        Node* current = head;
//        while (current->next != nullptr) {
//            current = current->next;
//        }
//
//        current->next = newNode;
//    }
//
//    // Function to display the linked list
//    void display() {
//        Node* current = head;
//        while (current != nullptr) {
//            std::cout << current->data << " ";
//            current = current->next;
//        }
//        std::cout << std::endl;
//    }
//};
//
//int main() {
//    // Create two linked lists
//    LinkedList list1;
//    LinkedList list2;
//
//    // Insert elements into the first linked list
//    list1.append(1);
//    list1.append(2);
//    list1.append(3);
//
//    // Insert elements into the second linked list
//    list2.append(4);
//    list2.append(5);
//    list2.append(6);
//
//    // Display the linked lists
//    std::cout << "Linked List 1: ";
//    list1.display();
//
//    std::cout << "Linked List 2: ";
//    list2.display();
//
//    return 0;
//}

#include <iostream>

struct Node {
    int data;
    Node* next;

    Node(int value) : data(value), next(nullptr) {}
};

class LinkedList {
private:
    Node* head;

public:
    LinkedList() : head(nullptr) {}

    void append(int value) {
        Node* newNode = new Node(value);
        if (head == nullptr) {
            head = newNode;
            return;
        }

        Node* current = head;
        while (current->next != nullptr) {
            current = current->next;
        }

        current->next = newNode;
    }

    void display() {
        Node* current = head;
        while (current != nullptr) {
            std::cout << current->data << " ";
            current = current->next;
        }
        std::cout << std::endl;
    }
};

int main() {
    LinkedList list1;
    LinkedList list2;

    int numElements1, numElements2;
    int value;

    // Input for the first linked list
    std::cout << "Enter the number of elements for Linked List 1: ";
    std::cin >> numElements1;

    std::cout << "Enter elements for Linked List 1:\n";
    for (int i = 0; i < numElements1; ++i) {
        std::cin >> value;
        list1.append(value);
    }

    // Input for the second linked list
    std::cout << "Enter the number of elements for Linked List 2: ";
    std::cin >> numElements2;

    std::cout << "Enter elements for Linked List 2:\n";
    for (int i = 0; i < numElements2; ++i) {
        std::cin >> value;
        list2.append(value);
    }

    // Display the linked lists
    std::cout << "Linked List 1: ";
    list1.display();

    std::cout << "Linked List 2: ";
    list2.display();

    return 0;
}
