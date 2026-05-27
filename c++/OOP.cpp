//#include<iostream>
//using namespace std;
//class employee
//{
//private:
//    int a,b,c;
//public:
//    int d,e;
//    void setData(int a1, int b1,int c1);
//    void getData(){
//    cout<<"Value of a is:"<<a<<endl;
//    cout<<"Value of b is:"<<b<<endl;
//    cout<<"Value of c is:"<<c<<endl;
//    cout<<"Value of d is:"<<d<<endl;
//    cout<<"Value of e is:"<<e<<endl;
//    }
//};
//void employee::setData(int a1, int b1,int c1){
//a=a1;
//b=b1;
//c=c1;
//}
//int main(){
//employee ab;
//ab.d=122;
//ab.e=84;
//ab.setData(1,2,3);
//ab.getData();
//return 0;
//}

//// OOPs - Classes and objects
//#include <iostream>
//#include <string>
//using namespace std;
//class binary
//{
//private:
//    string s;
//    void chk_bin(void);
//public:
//    void read(void);
//    void ones_compliment(void);
//    void display(void);
//};
//void binary::read(void)
//{
//    cout << "Enter a binary number" << endl;
//    cin >> s;
//}
//void binary::chk_bin(void)
//{
//    for (int i = 0; i < s.length(); i++)
//    {
//        if (s.at(i) != '0' && s.at(i) != '1')
//        {
//            cout << "Incorrect binary format" << endl;
//            exit(0);
//        }
//    }
//}
//void binary::ones_compliment(void)
//{
//    chk_bin();
//    for (int i = 0; i < s.length(); i++)
//    {
//        if (s.at(i) == '0')
//        {
//            s.at(i) = '1';
//        }
//       else
//        {
//            s.at(i) = '0';
//        }
//    }
//}
//void binary::display(void)
//{
//    cout<<"Displaying your binary number"<<endl;
//    for (int i = 0; i < s.length(); i++)
//    {
//        cout << s.at(i);
//    }
//    cout<<endl;
//}
//int main()
//{
//    binary b;
//    b.read();
//    // b.chk_bin();
//    b.display();
//    b.ones_compliment();
//    b.display();
//
//    return 0;
//}

//#include <iostream>
//using namespace std;
//class Shop
//{
//    int itemId[100];
//    int itemPrice[100];
//    int counter;
//
//public:
//    void initCounter(void) { counter = 0; }
//    void setPrice(void);
//    void displayPrice(void);
//};
//
//void Shop ::setPrice(void)
//{
//    cout << "Enter Id of your item no " << counter + 1 << endl;
//    cin >> itemId[counter];
//    cout << "Enter Price of your item" << endl;
//    cin >> itemPrice[counter];
//    counter++;
//}
//void Shop ::displayPrice(void)
//{
//    for (int i = 0; i < counter; i++)
//    {
//        cout << "The Price of item with Id " << itemId[i] << " is " << itemPrice[i] << endl;
//    }
//}
//int main()
//{
//    Shop dukaan;
//    dukaan.initCounter();
//    dukaan.setPrice();
//    dukaan.setPrice();
//    dukaan.setPrice();
//    dukaan.displayPrice();
//    return 0;
//}

//#include <iostream>
//using namespace std;
//class Employee
//{
//    int id;
//    static int count;
//public:
//    void setData(void)
//    {
//        cout << "Enter the id" << endl;
//        cin >> id;
//        count++;
//    }
//    void getData(void)
//    {
//        cout << "The id of this employee is " << id << " and this is employee number " << count << endl;
//    }
//    static void getCount(void){
//        // cout<<id; // throws an error
//        cout<<"The value of count is "<<count<<endl;
//    }
//};
//// Count is the static data member of class Employee
//int Employee::count; // Default value is 0
//int main()
//{
//    Employee harry, rohan, lovish;
//    harry.setData();
//    harry.getData();
//    Employee::getCount();
//    rohan.setData();
//    rohan.getData();
//    Employee::getCount();
//    lovish.setData();
//    lovish.getData();
//    Employee::getCount();
//    return 0;
//}

////Array of Objects & Passing Objects as Function Arguments in C+
//#include <iostream>
//using namespace std;
//class Employee
//{
//    int id;
//    int salary;
//public:
//    void setId(void)
//    {
//        salary = 122;
//        cout << "Enter the id of employee" << endl;
//        cin >> id;
//    }
//    void getId(void)
//    {
//        cout << "The id of this employee is " << id << endl;
//    }
//};
//int main()
//{
//    Employee fb[4];
//    for (int i = 0; i < 4; i++)
//    {
//        fb[i].setId();
//        fb[i].getId();
//    }
//    return 0;
//}

////FRIEND FUNCTIONS
//#include<iostream>
//using namespace std;
//class complex{
//int a,b;
//friend complex sumcomplex(complex o1,complex o2);
//public:
//    void setNum(int n1,int n2){
//    a=n1;
//    b=n2;
//    }
//    void printNum(){
//    cout<<"The complex number is: "<<a<<" + "<<b<<" i "<<endl;
//    }
//};
//complex sumcomplex(complex o1,complex o2){
//complex o3;
//o3.setNum((o1.a+o2.a),(o1.b+o2.b));
//return o3;
//}
//int main(){
//complex c1,c2,sum;
//c1.setNum(1,2);
//c1.printNum();
//
//c2.setNum(5,6);
//c2.printNum();
//
//sum=sumcomplex(c1,c2);
//sum.printNum();
//return 0;
//}

//#include<iostream>
//using namespace std;
//class c2;
//
//class c1{
//    int val1;
//    friend void exchange(c1 & , c2 &);
//    public:
//        void indata(int a){
//            val1 = a;
//        }
//
//        void display(void){
//            cout<< val1 <<endl;
//        }
//};
//
//class c2{
//    int val2;
//    friend void exchange(c1 &, c2 &);
//    public:
//        void indata(int a){
//            val2 = a;
//        }
//
//        void display(void){
//            cout<< val2 <<endl;
//        }
//};
//
//void exchange(c1 &x, c2 &y){
//    int tmp = x.val1;
//    x.val1 = y.val2;
//    y.val2 = tmp;
//}
//int main(){
//    c1 oc1;
//    c2 oc2;
//
//    oc1.indata(34);
//    oc2.indata(67);
//    exchange(oc1, oc2);
//
//    cout<<"The value of c1 after exchanging becomes: ";
//    oc1.display();
//    cout<<"The value of c2 after exchanging becomes: ";
//    oc2.display();
//
//    return 0;
//}

////-------------------Constructors------------------------
//#include <iostream>
//using namespace std;
//class Complex
//{
//    int a, b;
//public:
//    Complex(void); // Constructor declaration
//    void printNumber()
//    {
//        cout << "Your number is " << a << " + " << b << "i" << endl;
//    }
//};
//Complex ::Complex(void) // ----> This is a default constructor as it takes no parameters
//{
//    a = 10;
//    b = 5;
//}
//int main()
//{
//    Complex c1, c2, c3;
//    c1.printNumber();
//    c2.printNumber();
//    c3.printNumber();
//    return 0;
//}

//#include<iostream>
//using namespace std;
//class Complex
//{
//    int a, b;
//public:
//    Complex(int, int); // Constructor declaration
//    void printNumber()
//    {
//        cout << "Your number is " << a << " + " << b << "i" << endl;
//    }
//};
//Complex ::Complex(int x, int y) // ----> This is a parameterized constructor as it takes 2 parameters
//{
//    a = x;
//    b = y;
//}
//int main(){
//    // Implicit call
//    Complex a(4, 6);
//    a.printNumber();
//
//    // Explicit call
//    Complex b = Complex(5, 7);
//    b.printNumber();
//    return 0;
//}

//#include<iostream>
//using namespace std;
//class complex{
//int a,b;
//public:
//    complex(){
//    a=0;
//    b=0;
//    }
//    complex(int x,int y){
//    a=x;
//    b=y;
//    }
//    complex(int x){
//    a=x;
//    b=0;
//    }
//    void printnum(){
//     cout << "Your number is " << a << " + " << b << "i" << endl;
//    }
//};
//int main(){
//complex c1(4,6);
//c1.printnum();
//complex c2(5);
//c2.printnum();
//
//complex c3;
//c3.printnum();
//
//return 0;
//}

//#include<iostream>
//using namespace std;
//
//class Simple{
//    int data1;
//    int data2;
//    int data3;
//
//    public:
//        Simple(int a, int b=9, int c=8){
//            data1 = a;
//            data2 = b;
//            data3 = c;
//        }
//
//        void printData();
//
//};
//
//void Simple :: printData(){
//    cout<<"The value of data1, data2 and data3 is "<<data1<<", "<< data2<<" and "<< data3<<endl;
//}
//int main(){
//    Simple s(120);
//    s.printData();
//    return 0;
//}


//#include<iostream>
//using namespace std;
//
//
//class BankDeposit{
//    int principal;
//    int years;
//    float interestRate;
//    float returnValue;
//
//    public:
//        BankDeposit(){}
//        BankDeposit(int p, int y, float r); // r can be a value like 0.04
//        BankDeposit(int p, int y, int r); // r can be a value like 14
//        void show();
//};
//BankDeposit :: BankDeposit(int p, int y, float r)
//{
//    principal = p;
//    years = y;
//    interestRate = r;
//    returnValue = principal;
//    for (int i = 0; i < y; i++)
//    {
//        returnValue = returnValue * (1+interestRate);
//    }
//}
//
//BankDeposit :: BankDeposit(int p, int y, int r)
//{
//    principal = p;
//    years = y;
//    interestRate = float(r)/100;
//    returnValue = principal;
//    for (int i = 0; i < y; i++)
//    {
//        returnValue = returnValue * (1+interestRate);
//    }
//}
//
//void BankDeposit :: show(){
//    cout<<endl<<"Principal amount was "<<principal
//        << ". Return value after "<<years
//        << " years is "<<returnValue<<endl;
//}
//int main(){
//    BankDeposit bd1, bd2, bd3;
//    int p, y;
//    float r;
//    int R;
//
//
//    cout<<"Enter the value of p y and r"<<endl;
//    cin>>p>>y>>r;
//    bd1 = BankDeposit(p, y, r);
//    bd1.show();
//
//    cout<<"Enter the value of p y and R"<<endl;
//    cin>>p>>y>>R;
//    bd2 = BankDeposit(p, y, R);
//    bd2.show();
//    return 0;
//}

//#include<iostream>
//using namespace std;
//
//
//class Number{
//    int a;
//    public:
//        Number(){
//            a = 0;
//        }
//
//        Number(int num){
//            a = num;
//        }
//        // When no copy constructor is found, compiler supplies its own copy constructor
//        Number(Number &obj){
//            cout<<"Copy constructor called!!!"<<endl;
//            a = obj.a;
//        }
//
//        void display(){
//            cout<<"The number for this object is "<< a <<endl;
//        }
//};
//
//int main(){
//    Number x, y, z(45), z2;
//    x.display();
//    y.display();
//    z.display();
//
//    Number z1(z); // Copy constructor invoked
//    z1.display();
//
//    z2 = z; // Copy constructor not called
//    z2.display();
//
//    Number z3 = z; // Copy constructor invoked
//    z3.display();
//
//    // z1 should exactly resemble z  or x or y
//
//    return 0;
//}

//#include<iostream>
//using namespace std;
//
//// Destructor never takes an argument nor does it return any value
//int count=0;
//
//class num{
//    public:
//        num(){
//            count++;
//            cout<<"This is the time when constructor is called for object number"<<count<<endl;
//        }
//
//        ~num(){
//            cout<<"This is the time when my destructor is called for object number"<<count<<endl;
//            count--;
//        }
//};
//int main(){
//    cout<<"We are inside our main function"<<endl;
//    cout<<"Creating first object n1"<<endl;
//    num n1;
//    {
//        cout<<"Entering this block"<<endl;
//        cout<<"Creating two more objects"<<endl;
//        num n2, n3;
//        cout<<"Exiting this block"<<endl;
//    }
//    cout<<"Back to main"<<endl;
//    return 0;
//}
