//#include<iostream>
//using namespace std;
//int main(){
//    cout<<"Hello World";
//return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    int a=5,b=6;
//    char c='A';
//    float d=4.55;
//    cout<<" the value of a is "<<a<<"\n the value of b is "<<b<<"\n the value of c is "<<c<<"\n the value of d is "<<d;
//return 0;}

//#include<iostream>
//using namespace std;
//int main(){
//    int a,b;
//    cout<<"Enter the value :\n";
//    cin>>a;
//    cout<<"Enter the value : \n";
//    cin>>b;
//    cout<<"Sum is "<<a+b;
//return 0;
//}


// There are two types of header files:
// 1. System header files: It comes with the compiler
// 2. User defined header files: It is written by the programmer
// #include "this.h" //--> This will produce an error if this.h is no present in the current directory

//#include<iostream>
//using namespace std;
//int main(){
//    int a=4, b=5;
//    cout<<"Operators in C++:"<<endl;
//    cout<<"Following are the types of operators in C++"<<endl;
//    // Arithmetic operators
//    cout<<"The value of a + b is "<<a+b<<endl;
//    cout<<"The value of a - b is "<<a-b<<endl;
//    cout<<"The value of a * b is "<<a*b<<endl;
//    cout<<"The value of a / b is "<<a/b<<endl;
//    cout<<"The value of a % b is "<<a%b<<endl;
//    cout<<"The value of a++ is "<<a++<<endl;
//    cout<<"The value of a-- is "<<a--<<endl;
//    cout<<"The value of ++a is "<<++a<<endl;
//    cout<<"The value of --a is "<<--a<<endl;
//    cout<<endl;
//
//    // Assignment Operators --> used to assign values to variables
//    // int a =3, b=9;
//    // char d='d';
//
//    // Comparison operators
//    cout<<"Following are the comparison operators in C++"<<endl;
//    cout<<"The value of a == b is "<<(a==b)<<endl;
//    cout<<"The value of a != b is "<<(a!=b)<<endl;
//    cout<<"The value of a >= b is "<<(a>=b)<<endl;
//    cout<<"The value of a <= b is "<<(a<=b)<<endl;
//    cout<<"The value of a > b is "<<(a>b)<<endl;
//    cout<<"The value of a < b is "<<(a<b)<<endl;
//
//    // Logical operators
//    cout<<"Following are the logical operators in C++"<<endl;
//    cout<<"The value of this logical and operator ((a==b) && (a<b)) is:"<<((a==b) && (a<b))<<endl;
//    cout<<"The value of this logical or operator ((a==b) || (a<b)) is:"<<((a==b) || (a<b))<<endl;
//    cout<<"The value of this logical not operator (!(a==b)) is:"<<(!(a==b))<<endl;
//
//
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int c = 45;
//int main(){
    // int a, b, c;
    // cout<<"Enter the value of a:"<<endl;
    // cin>>a;
    // cout<<"Enter the value of b:"<<endl;
    // cin>>b;
    // c = a + b;
    // cout<<"The sum is "<<c<<endl;
    // cout<<"The global c is "<<::c;
//    return 0;
//}


//#include<iostream>
//using namespace std;
//int c = 45;
//int main(){
//     float d=34.4F;
//     long double e = 34.4L;
//     cout<<"The size of 34.4 is "<<sizeof(34.4)<<endl;
//     cout<<"The size of 34.4f is "<<sizeof(34.4f)<<endl;
//     cout<<"The size of 34.4F is "<<sizeof(34.4F)<<endl;
//     cout<<"The size of 34.4l is "<<sizeof(34.4l)<<endl;
//     cout<<"The size of 34.4L is "<<sizeof(34.4L)<<endl;
//     cout<<"The value of d is "<<d<<endl<<"The value of e is "<<e;
//
//    // *************Reference Variables****************
//     float x = 455;
//     float & y = x;
//    cout<<x<<endl;
//     cout<<y<<endl;
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//
//    // *************Typecasting****************
//    int a = 45;
//    float b = 45.46;
//    cout<<"The value of a is "<<(float)a<<endl;
//    cout<<"The value of a is "<<float(a)<<endl;
//
//    cout<<"The value of b is "<<(int)b<<endl;
//    cout<<"The value of b is "<<int(b)<<endl;
//    int c = int(b);
//    cout<<"The expression is "<<a + b<<endl;
//    cout<<"The expression is "<<a + int(b)<<endl;
//    cout<<"The expression is "<<a + (int)b<<endl;
//    return 0;
//}

//#include<iostream>
//using namespace std;//using constants
//int main(){
//     int a = 34;
//     cout<<"The value of a was: "<<a;
//     a = 45;
//     cout<<"The value of a is: "<<a;
//     const int a = 3;
//     cout<<"The value of a was: "<<a<<endl;
//     a = 45; // You will get an error because a is a constant
//     cout<<"The value of a is: "<<a<<endl;
//    return 0;
//}


//#include<iostream>
//#include<iomanip>
//using namespace std;
//int main(){
//     int a =3, b=78, c=1233;
//     cout<<"The value of a without setw is: "<<a<<endl;
//     cout<<"The value of b without setw is: "<<b<<endl;
//     cout<<"The value of c without setw is: "<<c<<endl;
//
//     cout<<"The value of a is: "<<setw(4)<<a<<endl;
//     cout<<"The value of b is: "<<setw(10)<<b<<endl;
//     cout<<"The value of c is: "<<setw(4)<<c<<endl;
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//int age;
//cout<<"Enter the age \n";
//cin>>age;
//if(age<18){
//    cout<<"Cannot vote";
//}else if(age==18){
//cout<<"Can be a special case"<<endl;
//}else{
//cout<<"Can vote"<<endl;}
//return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
//    int age;
//    cout<< "Tell me your age"<<endl;
//    cin>>age;
//    switch (age)
//    {
//    case 18:
//        cout<<"You are 18"<<endl;
//        break;
//    case 22:
//        cout<<"You are 22"<<endl;
//        break;
//    case 2:
//        cout<<"You are 2"<<endl;
//        break;
//    default:
//    cout<<"No special cases"<<endl;
//        break;
//    }
//    cout<<"Done with switch case";
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main()
//{
//    for(int i=0;i<11;i++){
//        cout<<i<<endl;
//    }
//    int a=0,b=0;
//    while(a<11){
//        cout<<a<<endl;
//        a++;
//    }
//    do{
//        cout<<b<<endl;
//        b++;
//    }while(b<11);
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main()
//{
//    int a=1;
//    do{
//        cout<<"6 * "<<a<<" = "<<6*a<<endl;
//        a++;
//    }while(a<11);
//    return 0;
//}

//#include<iostream>
//using namespace std;
//
//int main(){
//    // What is a pointer? ----> Data type which holds the address of other data types
//    int a=3;
//    int* b;
//    b = &a;
//
//    // & ---> (Address of) Operator
//    cout<<"The address of a is "<<&a<<endl;
//    cout<<"The address of a is "<<b<<endl;
//
//    // * ---> (value at) Dereference operator
//    cout<<"The value at address b is "<<*b<<endl;
//
//    // Pointer to pointer
//    int** c = &b;
//    cout<<"The address of b is "<<&b<<endl;
//    cout<<"The address of b is "<<c<<endl;
//    cout<<"The value at address c is "<<*c<<endl;
//    cout<<"The value at address value_at(value_at(c)) is "<<**c<<endl;
//
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int main(){
////     Array Example
//    int marks[] = {23, 45, 56, 89};
//
//    int mathMarks[4];
//    mathMarks[0] = 2278;
//    mathMarks[1] = 738;
//    mathMarks[2] = 378;
//    mathMarks[3] = 578;
//
//    cout<<"These are math marks"<<endl;
//    cout<<mathMarks[0]<<endl;
//    cout<<mathMarks[1]<<endl;
//    cout<<mathMarks[2]<<endl;
//    cout<<mathMarks[3]<<endl;
//
//  //   You can change the value of an array
//    marks[2] = 455;
//    cout<<"These are marks"<<endl;
//     cout<<marks[0]<<endl;
//     cout<<marks[1]<<endl;
//     cout<<marks[2]<<endl;
//     cout<<marks[3]<<endl;
//
//    for (int i = 0; i < 4; i++)
//    {
//        cout<<"The value of marks "<<i<<" is "<<marks[i]<<endl;
//    }
//
////     Quick quiz: do the same using while and do-while loops?
//
////     Pointers and arrays
//    int* p = marks;
//    cout<<*(p++)<<endl;
//    cout<<*(++p)<<endl;
//     cout<<"The value of *p is "<<*p<<endl;
//     cout<<"The value of *(p+1) is "<<*(p+1)<<endl;
//     cout<<"The value of *(p+2) is "<<*(p+2)<<endl;
//     cout<<"The value of *(p+3) is "<<*(p+3)<<endl;
//
//    return 0;
//}

//#include<iostream>
//using namespace std;
//typedef struct employee
//{
//    /* data */
//    int eId; //4
//    char favChar; //1
//    float salary; //4
//} ep;
//
//union money
//{
//    /* data */
//    int rice; //4
//    char car; //1
//    float pounds; //4
//};
//
//
//int main(){
//    enum Meal{ breakfast, lunch, dinner};
//    Meal m1 = lunch;
//    cout<<(m1==2);
//    // cout<<breakfast;
//    // cout<<lunch;
//    // cout<<dinner;
//    // union money m1;
//    // m1.rice = 34;
//    // m1.car = 'c';
//    // cout<<m1.car;
//
//    // ep harry;
//    // struct employee shubham;
//    // struct employee rohanDas;
//    // harry.eId = 1;
//    // harry.favChar = 'c';
//    // harry.salary = 120000000;
//    // cout<<"The value is "<<harry.eId<<endl;
//    // cout<<"The value is "<<harry.favChar<<endl;
//    // cout<<"The value is "<<harry.salary<<endl;
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int sum(int a1,int b1){
//int c=a1+b1;
//return c;}
//int main(){
//int a,b;
//cout<<"Enter the two numbers:"<<endl;
//cin>>a>>b;
//cout<<"The sum is: "<<sum(a,b)<<endl;
//return 0;
//}

//#include<iostream>
//using namespace std;
//int sum(int a1,int b1);
//int main(){
//int a,b;
//cout<<"Enter the two numbers:"<<endl;
//cin>>a>>b;
//cout<<"The sum is: "<<sum(a,b)<<endl;
//return 0;
//}
//int sum(int a1,int b1){
//int c=a1+b1;
//return c;}
//
//#include<iostream>
//using namespace std;
//int sum(int a, int b){
//    int c = a + b;
//    return c;
//}
//// This will not swap a and b
//void swap(int a, int b){ //temp a b
//    int temp = a;        //4   4  5
//    a = b;               //4   5  5
//    b = temp;            //4   5  4
//}
//// Call by reference using pointers
//void swapPointer(int* a, int* b){ //temp a b
//    int temp = *a;          //4   4  5
//    *a = *b;               //4   5  5
//    *b = temp;            //4   5  4
//}
//// Call by reference using C++ reference Variables
//// int &
//void swapReferenceVar(int &a, int &b){ //temp a b
//    int temp = a;          //4   4  5
//    a = b;               //4   5  5
//    b = temp;            //4   5  4
//    // return a;
//}
//int main(){
//    int x =4, y=5;
//    // cout<<"The sum of 4 and 5 is "<<sum(a, b);
//    cout<<"The value of x is "<<x<<" and the value of y is "<<y<<endl;
//    // swap(x, y); // This will not swap a and b
//    // swapPointer(&x, &y); //This will swap a and b using pointer reference
//    swapReferenceVar(x, y); //This will swap a and b using reference variables
//    // swapReferenceVar(x, y) = 766; //This will swap a and b using reference variables
//    cout<<"The value of x is "<<x<<" and the value of y is "<<y<<endl;
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int fib(int n){
//    if(n<2){
//        return 1;
//    }
//    return fib(n-2) + fib(n-1);
//}
//int factorial(int n){
//    if (n<=1){
//        return 1;
//    }
//    return n * factorial(n-1);
//}
//int main(){
//    int a;
//    cout<<"Enter a number"<<endl;
//    cin>>a;
//    cout<<"The factorial of "<<a<< " is "<<factorial(a)<<endl;
//    cout<<"The term in fibonacci sequence at position "<<a<< " is "<<fib(a)<<endl;
//    return 0;
//}

//#include<iostream>
//using namespace std;
//int sum(float a, int b){
//    cout<<"Using function with 2 arguments"<<endl;
//    return a+b;
//}
//int sum(int a, int b, int c){
//    cout<<"Using function with 3 arguments"<<endl;
//    return a+b+c;
//}
//int volume(double r, int h){
//    return(3.14 * r *r *h);
//}
//int volume(int a){
//    return (a * a * a);
//}
//int volume (int l, int b, int h){
//    return (l*b*h);
//}
//int main(){
//    cout<<"The sum of 3 and 6 is "<<sum(3,6)<<endl;
//    cout<<"The sum of 3, 7 and 6 is "<<sum(3, 7, 6)<<endl;
//    cout<<"The volume of cuboid of 3, 7 and 6 is "<<volume(3, 7, 6)<<endl;
//    cout<<"The volume of cylinder of radius 3 and height 6 is "<<volume(3, 6)<<endl;
//    cout<<"The volume of cube of side 3 is "<<volume(3)<<endl;
//    return 0;
//}

