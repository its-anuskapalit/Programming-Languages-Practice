//#include<iostream>
//using namespace std;
//int main(){
//    cout<<"hello its polly! "<<endl;
//return 0;
//}

//// write a program that will ask for a person's inital letter and then it will return or print hello with that initial letter.!
//#include<iostream>
//using namespace std;
//int main(){
//    char ch;
//    cout<<"Enter your initials"<<endl;
//    cin>>ch;
//    cout<<"Hello "<<ch<<endl;
//return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//
//int main(){
//
//    int a = 10;
//    cout<<++a<<endl;
//    cout<<a++<<endl;
//    cout<<a<<endl;
//
//    return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//
//int main(){
//    // write a program to take input of an integer and we are gonna return
//    // square of that integers next number
//    // 6 -> 49
//    int a;
//    cout<<"Enter a number :";
//    cin>>a;
//    a++;
//    cout<<"square of the number is : "<<a*a<<endl;
//    return 0;
//}

//// write a program to greet a user with it's gender specific greetings
//// Hello Mr. Y
//// Hello Ms. L
//#include<iostream>
//using namespace std;
//int main(){
//    char ch;
//    cout<<"Enter your first letter of your name : ";
//    cin>>ch;
//    int n;
//    cout<<"Select your gender"<<endl;
//    cout<<"1.Male"<<endl;
//    cout<<"2.Female"<<endl;
//    cout<<"Enter the choice: ";
//    cin>>n;
//    if(n==1){
//        cout<<"Hello Mr. "<<ch<<endl;
//    }else if(n==2){
//    cout<<"Hello Ms. "<<ch<<endl;
//    }else{
//         cout<<"Wrong input's"<<endl;
//    }
//
//return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    char ch ;
//    cout<<"Enter your first letter of name :";
//    cin>>ch;
//    char op;
//    cout<<"What's your gender ?(g/b)";
//    cin>>op;
//    switch(op){
//        case 'g':
//        cout<<"Hello Ms. "<<ch<<endl;
//        break;
//        case 'b' :
//        cout<<"Hello Mr. "<<ch<<endl;
//        break;
//        default:
//        cout<<"Wrong input"<<endl;
//    }
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    //using extra variable
//    int a,b;
//    cin>>a>>b;
//    int c=a;
//    a=b;
//    b=c;
//    cout<<a<<" "<<b<<endl;
//return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    //without using extra variable
//    int a,b;
//    cin>>a>>b;
////    a = a+b;
////    b = a-b;
////    a = a-b;
//// 2 ,3
//    swap(a,b);
//    cout<<a<<" "<<b<<endl;
//return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    cout<<"Please select an option: "<<endl;
//    cout<<"1. Add"<<endl;
//    cout<<"2. minus"<<endl;
//    cout<<"3. Multiply"<<endl;
//    cout<<"4. divide"<<endl;
//    int ch;
//    cin>>ch;
//
//    if(ch == 1){
//        cout<<"Enter 2 numbers to add : ";
//        int a,b;
//        cin>>a>>b;
//        cout<<"Sum of them is "<<a+b<<endl;
//    }else if(ch == 2){
//        cout<<"Enter 2 numbers to minu : ";
//        int a,b;
//        cin>>a>>b;
//        if(a > b )cout<<"Sub of given num is "<<a-b<<endl;
//        else cout<<"Sub of given num is "<<b-a<<endl;
//    }else if(ch == 3){
//        cout<<"Enter 2 numbers to multiply : ";
//        int a,b;
//        cin>>a>>b;
//        cout<<"Product of given num is "<<a*b<<endl;
//    }else{
//        cout<<"Enter 2 numbers to divide : ";
//        int a,b;
//        cin>>a>>b;
//        if(b !=0 && a >= b)cout<<"questionet is "<<a/b<<endl;
//        else if(a <= b && a != 0) cout<<"questionet is "<<b/a<<endl;
//        else cout<<"Not a valid situation.!!"<<endl;
//    }
//
//return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//int main(){
//   bool flag = 1;
//    while(flag){
//        cout<<"1. Add"<<endl;
//    cout<<"2. minus"<<endl;
//    cout<<"3. Multiply"<<endl;
//    cout<<"4. divide"<<endl;
//
//    int ch;
//    cin>>ch;
//
//    if(ch == 1){
//        cout<<"Enter 2 numbers to add : ";
//        int a,b;
//        cin>>a>>b;
//        cout<<"Sum of them is "<<a+b<<endl;
//    }else if(ch == 2){
//        cout<<"Enter 2 numbers to minu : ";
//        int a,b;
//        cin>>a>>b;
//        if(a > b )cout<<"Sub of given num is "<<a-b<<endl;
//        else cout<<"Sub of given num is "<<b-a<<endl;
//    }else if(ch == 3){
//        cout<<"Enter 2 numbers to multiply : ";
//        int a,b;
//        cin>>a>>b;
//        cout<<"Product of given num is "<<a*b<<endl;
//    }else{
//        cout<<"Enter 2 numbers to divide : ";
//        int a,b;
//        cin>>a>>b;
//        if(b !=0 && a >= b)cout<<"questionet is "<<a/b<<endl;
//        else if(a <= b && a != 0) cout<<"questionet is "<<b/a<<endl;
//        else cout<<"Not a valid situation.!!"<<endl;
//    }
//    char ch2;
//    cout<<"Do you want to continue ? (y/n) : ";
//    cin>>ch2;
//    if(ch2 == 'n')flag = 0;
//    }
//
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    int mt,at;
//    int ans=0;
//    cin>>mt>>at;
//    for(int i = 1;i<=mt;i++){
//        ans+=10;
//        mt--;
//        if(i%5 == 0 && at > 0){
//            mt++;
//            at--;
//        }
//    }
//    cout<<"maximum distance covered is "<<ans<<endl;
//return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//int main(){
//    int a,b,c;
//    cout<<"enter 3 numbers";
//    cin>>a>>b>>c;
//    if(a > b){
//        if(a > c){
//            cout<<" max is "<<a<<endl;
//        }else cout<<"max is "<<c<<endl;
//    }else{
//
//        (b>c) ? cout<<"Max is "<<b<<endl : cout<<"Max is "<<c<<endl;
//    }
//
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    int arr[5];
//    cout<<"Enter 5 numbers"<<endl;
//    for(int i=0;i<5;i++){
//        cin>>arr[i];
//    }
//     int ch;
//    cout<<"choose a number b/w 1-5 : ";
//    cin>>ch;
//    cout<<endl;
//    // deletion
//    for(int i = ch-1;i<4;i++){
//        arr[i] = arr[i+1];
//    }
//
//    for(int i = 0;i<4;i++){
//        cout<<arr[i]<<" ";
//    }
//    cout<<endl;
//return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//int main(){
//    int n;
//    cin>>n;
//    int freq[] = {0,0,0,0,0,0,0,0,0,0};
//    bool ans = 1;
//    for(int i = 1;i<=3;i++){
//        int newN = i*n;
//
//        while(newN){
//            int d = newN%10;
//            newN/=10;
//            if(freq[d] > 0){
//                ans = 0;
//                break;
//            }
//            freq[d]++;
//        }
//        if(ans == 0)break;
//    }
//
//    for(int i = 1;i<10;i++){
//        if(freq[i] == 0)ans = 0;
//    }
//
//    if(ans){
//        cout<<"Given number is fasinating"<<endl;
//    }else cout<<"Given number is not fasinating"<<endl;
//
//    return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//int main(){
//    int n = 5;
//    int arr[] = {4,1,6,2,3};
//    // inbuild sort
//    sort(arr,arr+n);
//    for(int i = 0;i<n;i++)cout<<arr[i]<<" ";
//    return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//int main(){
//    int arr1[] = {2,6,7};
//    int arr2[] = {1,3,5,8,9};
//    int arr3[8];
//    int j = 0;
//    for(int i = 0;i<3;i++){
//        arr3[j] = arr1[i];
//        j++;
//    }
//    for(int i =0;i<5;i++){
//        arr3[j] = arr2[i];
//        j++;
//    }
//    sort(arr3,arr3+8);
//    for(int i = 0;i<8;i++)
//    cout<<arr3[i]<<endl;
//    return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//int main(){
//    int arr1[] = {2,6,7};
//    int arr2[] = {1,3,5,8,9};
//    int i=0;
//    int j=0,k=0;
//    int arr3[8];
//    int s1=3;
//    int s2=5;
//    while(i<s1 && i<s2){
//        if(arr1[i]<=arr2[j]){
//            arr3[k]=arr1[i];
//            i++;
//        }else{
//        arr3[k]=arr1[j];
//        k++;
//        }
//    }
//    while (i<s1){
//    arr3[k]=arr2[j];
//    j++;
//    k++;
//    }
//    for(int l=0;l<8;l++){
//        cout<<arr3[l];
//    }
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//  int arr1[]={2,6,7};
//  int arr2[]={1,3,5,8,9};
//  int i=0,j=0;
//  int arr3[8];
//  int s1=3,s2=5,k=0;
//  while(i<s1 && j<s2){
//    if(arr1[i]<=arr2[j]){
//        arr3[k]=arr1[i];
//        i++;
//    }else{
//    arr3[k]=arr2[i];
//    j++;
//    }k++;
//  }  while(i < s1){
//        arr3[k] = arr1[i];
//        i++;
//        k++;
//    }
//
//
//    while(j < s2){
//        arr3[k] = arr2[j];
//        j++;
//        k++;
//    }
//
//    for(int l = 0;l<8;l++)cout<<arr3[l]<<" ";
//    cout<<endl;
//
//return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//int sum(int a){
//    return a;
//}
//int sum(int a,int b){
//    return a+b;
//}
//int sum(int a,int b,int c){
//    return a+b+c;
//}
//int sum(int a ,int b ,int c ,int d){
//    return a+b+c+d;
//}
//void cal(){
//    cout<<"Choose "<<endl;
//    cout<<"1. Sum"<<endl;
//    cout<<"2> multiply"<<endl;
//    int ch ;
//    cin>>ch;
//    if(ch == 1){
//        int n;
//        cout<<"How many numbers you want to input"<<endl;
//        cin>>n;
//        int arr[n];
//        for(int i = 0;i<n;i++)cin>>arr[i];
//        cout<<"Sum of the elements is : "<<sum(arr[0])<<endl;
//        cout<<"Sum of the elements is : "<<sum(arr[0],arr[1])<<endl;
//        cout<<"Sum of the elements is : "<<sum(arr[0],arr[1],arr[2])<<endl;
//    }else{
//
//        int arr[] = {1,1,1,1};
//        int n;
//        cout<<"How many numbers you want to input"<<endl;
//        cin>>n;
//        for(int i = 0;i<n;i++)cin>>arr[i];
//        int p = 1;
//        for(int i = 0;i<4;i++)p*=arr[i];
//        cout<<"product is "<<p<<endl;
//    }
//    return ;
//}
//
//int main(){
//    bool f = 1;
//    while(f){
//        cout<<"You want to calculate ? (y/n) : ";
//        char ch;
//        cin>>ch;
//        if(ch == 'y')cal();
//        else f= 0;
//    }
//
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int Max(int a,int b){
//return (a>b? a:b);
//}
//int Max(int a,int b,int c){
//    if(a>b){
//        if(a>c)return a;
//        else return c;
//    }else{
//    if(b>c)return b;
//    else return c;
//    }
//}
//int Max(int a,int b,int c,int d){
//    return Max(Max(a,b,c),d);
//}
//int main(){
//return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    int b=100;
//    int p,r,q;
//    cout<<"enter amt spend: "<<endl;
//    cin>>p;
//    r=p%10;
//    q=p/10;
//    if(r< 6){
//        p=q*10;
//    }else{
//    p=(q+1)*10;
//    }
//    cout<<(b-p);
//    cin>>pa;
//return 0;
//}


//#include <iostream>
//using namespace std;
//
//class DayOfWeek {
//private:
//    int dayNumber;
//
//public:
//    DayOfWeek(int num) {
//        dayNumber = num;
//    }
//
//    void printDay() {
//        switch (dayNumber) {
//            case 1:
//                cout << "Sunday" << endl;
//                break;
//            case 2:
//                cout << "Monday" << endl;
//                break;
//            case 3:
//                cout << "Tuesday" << endl;
//                break;
//            case 4:
//                cout << "Wednesday" << endl;
//                break;
//            case 5:
//                cout << "Thursday" << endl;
//                break;
//            case 6:
//                cout << "Friday" << endl;
//                break;
//            case 7:
//                cout << "Saturday" << endl;
//                break;
//            case 0:
//                cout << "Weekend" << endl;
//                break;
//            default:
//                cout << "Invalid" << endl;
//                break;
//        }
//    }
//};
//
//int main() {
//    int num;
//
//    cout << "Enter a number (1-7): ";
//    cin >> num;
//
//    DayOfWeek day(num);
//    day.printDay();
//
//    return 0;
//}

//#include <iostream>
//using namespace std;
//
//class Operation {
//private:
//    int a;
//    int b;
//
//public:
//    void get() {
//        cout << "Enter value for 'a': ";
//        cin >> a;
//
//        cout << "Enter value for 'b': ";
//        cin >> b;
//    }
//
//    void sum() {
//        cout << "Sum of a and b: " << (a + b) << endl;
//    }
//
//    void difference() {
//        cout << "Difference between a and b: " << (a - b) << endl;
//    }
//
//    void product() {
//        cout << "Product of two numbers: " << (a * b) << endl;
//    }
//
//    void division() {
//        if (b != 0) {
//            cout << "Division of a by b: " << (static_cast<double>(a) / b) << endl;
//        } else {
//            cout << "Division by zero is not possible." << endl;
//        }
//    }
//
//    void modulus() {
//        if (b != 0) {
//            cout << "Modulus of a by b: " << (a % b) << endl;
//        } else {
//            cout << "Error: Modulus by zero is not allowed." << endl;
//        }
//    }
//};
//
//int main() {
//    Operation op;
//
//    op.get();
//    op.sum();
//    op.difference();
//    op.product();
//    op.division();
//    op.modulus();
//
//    return 0;
//}
//#include <iostream>
//
//enum class LetterType {
//    Vowel,
//    Consonant,
//    Invalid
//};
//
//class LetterAnalyzer {
//public:
//    static LetterType analyze(char letter) {
//        if ((letter >= 'a' && letter <= 'z') || (letter >= 'A' && letter <= 'Z')) {
//            switch (tolower(letter)) {
//                case 'a':
//                case 'e':
//                case 'i':
//                case 'o':
//                case 'u':
//                    return LetterType::Vowel;
//                default:
//                    return LetterType::Consonant;
//            }
//        } else {
//            return LetterType::Invalid;
//        }
//    }
//};
//
//int main() {
//    char input;
//
//    std::cout << "Enter a single character: ";
//    std::cin >> input;
//
//    LetterType result = LetterAnalyzer::analyze(input);
//
//    switch (result) {
//        case LetterType::Vowel:
//            std::cout << "Vowel\n";
//            break;
//        case LetterType::Consonant:
//            std::cout << "Consonant\n";
//            break;
//        case LetterType::Invalid:
//            std::cout << "Invalid input\n";
//            break;
//    }
//
//    return 0;
//}

//#include <iostream>
//#include <cmath>
//#include <iomanip>
//
//const double Pi = 3.14159265358979323846;
//
//struct Circle {
//    double radius;
//    double circumference;
//    double area;
//};
//
//int main() {
//    Circle garden;
//
//    std::cout << "Enter the radius of the circular garden: ";
//    std::cin >> garden.radius;
//
//    garden.circumference = 2 * Pi * garden.radius;
//    garden.area = Pi * garden.radius * garden.radius;
//
//    std::cout << std::fixed << std::setprecision(2);
//    std::cout << "Circumference of the garden: " << garden.circumference << " units\n";
//    std::cout << "Area of the garden: " << garden.area << " square units\n";
//
//    return 0;
//}

//#include <iostream>
//#include <string>
//#include <iomanip>
//
//struct Student {
//    int rollNumber;
//    std::string name;
//    int marks[5];
//    int total;
//    double average;
//    std::string result;
//};
//
//int main() {
//    Student student;
//
//    std::cout << "Enter Roll Number: ";
//    std::cin >> student.rollNumber;
//
//    std::cout << "Enter Name: ";
//    std::cin.ignore(); // Clear the newline character from previous input
//    getline(std::cin, student.name);
//
//    std::cout << "Enter marks for 5 subjects:\n";
//    for (int i = 0; i < 5; ++i) {
//        std::cout << "Subject " << (i + 1) << ": ";
//        std::cin >> student.marks[i];
//    }
//
//    student.total = 0;
//    for (int i = 0; i < 5; ++i) {
//        student.total += student.marks[i];
//    }
//
//    student.average = static_cast<double>(student.total) / 5.0;
//
//    if (student.average >= 75) {
//        student.result = "Distinction";
//    } else if (student.average >= 60) {
//        student.result = "First Class";
//    } else if (student.average >= 50) {
//        student.result = "Second Class";
//    } else {
//        student.result = "Fail";
//    }
//
//    int numFailedSubjects = 0;
//    for (int i = 0; i < 5; ++i) {
//        if (student.marks[i] < 50) {
//            numFailedSubjects++;
//        }
//    }
//
//    if (numFailedSubjects >= 3) {
//        student.result = "Fail";
//    }
//
//    std::cout << "\nStudent Details:\n";
//    std::cout << "Roll Number: " << student.rollNumber << "\n";
//    std::cout << "Name: " << student.name << "\n";
//    std::cout << "Total Marks: " << student.total << "\n";
//    std::cout << "Average: " << std::fixed << std::setprecision(2) << student.average << "\n";
//    std::cout << "Result: " << student.result << "\n";
//
//    return 0;
//}

//#include <iostream>
//#include <string>
//int main() {
//    int size;
//    std::cin >> size;
//    std::string arr[size];
//    for (int i = 0; i < size; ++i) {
//        std::cin >> arr[i];
//    }
//    std::string searchStr;
//    std::cin >> searchStr;
//    int foundIndex = -1;
//    for (int i = 0; i < size; ++i) {
//        if (arr[i] == searchStr) {
//            foundIndex = i;
//            break;
//        }
//    }
//    if (foundIndex != -1) {
//        std::cout << "String found at index: " << foundIndex << "\n";
//    } else {
//        std::cout << "String not found.\n";
//    }
//
//    return 0;
//}
//#include<bits/stdc++.h>
//using namespace std;
//
//void insertion_sort(vector<int>&v){
//    for(int i = 1;i<v.size();i++){
//        int key = v[i];
//        int j = i-1;
//        while(j >= 0 && v[j] > key){
//            v[j+1] = v[j];
//            j--;
//        }
//        v[j] = key;
//    }
//    return ;
//}
//
//int main(){
//    return 0;
//}
//#include<bits/stdc++.h>
//using namespace std;
//
//void selection_sort(vector<int>&v){
//    for(int i = 0;i<v.size();i++){
//        int minI = i;
//        for(int j = i+1;j<v.size();j++){
//            if(v[j] < v[minI]){
//                minI = j;
//            }
//        }
//        if(minI!= i){
//            swap(v[minI],v[i]);
//        }
//    }
//    return;
//}
//
//int main(){
//    return 0;
//}
//#include<bits/stdc++.h>
//using namespace std;
//
//void bubble_sort(vector<int>&v){
//    for(int i = 0;i<v.size()-1;i++){
//        for(int j = 0;j<v.size()-i-1;j++){
//            if(v[j] > v[j+1])swap(v[i],v[j+1]);
//        }
//    }
//    return;
//}
//
//int main(){
//    return 0;
//}
//#include<bits/stdc++.h>
//using namespace std;
//void add(int&b){
//    b++;
//    return;
//}
//int main(){
//    int a = 10;
//    add(a);
//    cout<<a<<endl;
//     int* ptr = &a;
//     cout<<ptr<<" "<<&a<<endl;
//     cout<<*ptr<<endl;
//
//     int** ptr2 = &ptr;
//
//    char ch = 'A';
//     char*pc = &ch;
//
//     if(sizeof(ptr) == sizeof(pc)){
//         cout<<"Same"<<endl;
//     }else cout<<"Not same"<<endl;
//
////     difference b/w reference and pointer
////     referance is diff name of the same varibale
//     int abhishek = 10;
//     int&bharti = abhishek;
//
//
//     int arr[] = {0,1,2,3};
//
//     cout<<arr<<" "<<&arr[0]<<endl;
//     cout<<arr[0]<<" "<<*(arr+0)<<endl;
//     cout<<arr[2]<<" "<<*(arr+2)<<endl;
//
////    // wild pointer
////    int*ptr;
////    cout<<ptr<<endl;
////    cout<<ptr+1<<endl;
////    cout<<ptr+2<<endl;
//
//    return 0;
//}

//#include<bits/stdc++.h>
//using namespace std;
//
////self referencial class
//class LLNode{
//    public:
//    int data;
//    LLNode*next;
//
//    void init(int d){
//        data = d;
//        next = NULL;
//    }
//
//    void init(int d,LLNode*ptr){
//        data = d;
//        next = ptr;
//    }
//
//};
//
//LLNode* make(){
//    int val;
//    cin>>val;
//    if(val == -1)return NULL;
//    LLNode*head = new LLNode;
//    head->init(val);
//    LLNode*tail = head;
//    while(1){
//        cin>>val;
//        if(val ==-1)break;
//        LLNode*nn = new LLNode;
//        nn->init(val);
//        tail->next = nn;
//        tail = tail->next;
//    }
//    return head;
//}
//void print(LLNode*head){
//    while(head){
//        cout<<head->data<<"->";
//        head = head->next;
//    }
//    return;
//}
//int main(){
//    LLNode*head = make();
//    return 0;
//}
#include <iostream>
#include <vector>
#include <unordered_map>

std::vector<int> twoSum(std::vector<int>& nums, int target) {
    std::unordered_map<int, int> numToIndex;

    for (int i = 0; i < nums.size(); ++i) {
        int complement = target - nums[i];

        // Check if the complement exists in the map
        if (numToIndex.find(complement) != numToIndex.end()) {
            return {numToIndex[complement], i};
        }

        // Store the current number and its index in the map
        numToIndex[nums[i]] = i;
    }

    // If no solution is found, return an empty vector
    return {};
}

int main() {
    std::vector<int> nums = {2, 7, 11, 15};
    int target = 9;

    std::vector<int> result = twoSum(nums, target);

    if (!result.empty()) {
        std::cout << "Indices of the two numbers that add up to the target: " << result[0] << " and " << result[1] << std::endl;
    } else {
        std::cout << "No solution found." << std::endl;
    }

    return 0;
}
