//-------------Inheritance----------
//#include<iostream>
//using namespace std;
//class Employee{
//public:
//    int id;
//    float salary;
//    Employee(int inpId){
//    id=inpId;
//    salary=456.987;
//    }
//    Employee(){};
//};
//
////Derived class
//class programmer: public Employee{
//public:
//    int lang;
//    programmer(int inpId){
//    id=inpId;
//    lang=9;
//    }
//    void getdata(){
//    cout<<id<<endl;
//    }
//    };
//    int main(){
//        Employee harry(1),rohan(2);
//        cout<<harry.salary<<endl;
//        cout<<rohan.salary<<endl;
//        cout<<harry.id<<endl;////1
//        cout<<rohan.id<<endl;////2
//
//        programmer skill(3);
//        cout<<skill.lang<<endl;
//        cout<<skill.id<<endl;////3
//    return 0;}

////Single inheritances
//#include <iostream>
//using namespace std;
//class base{
//int data1;
//public:
//    int data2;
//    int get_data1();
//    int get_data2();
//    void set_data();
//};
//void base::set_data(){
//data1=10;
//data2=20;
//}
//int base::get_data1(){
//return data1;
//}
//int base::get_data2(){
//return data2;
//}
//class derived:public base{
//int data3;
//public:
//    void process();
//    void display();
//};
//void derived::process(){
//data3=get_data2()*get_data1();
//}
//void derived ::display()
//{
//    cout << "Value of data 1 is " << get_data1() << endl;
//    cout << "Value of data 2 is " << data2 << endl;
//    cout << "Value of data 3 is " << data3 << endl;
//}
//int main(){
//derived der;
//der.set_data();
//der.process();
//der.display();
//}


////multilevel inheritances
//#include <iostream>
//using namespace std;
//
//class Student
//{
//protected:
//    int roll_number;
//
//public:
//    void set_roll_number(int);
//    void get_roll_number(void);
//};
//
//void Student ::set_roll_number(int r)
//{
//    roll_number = r;
//}
//
//void Student ::get_roll_number()
//{
//    cout << "The roll number is " << roll_number << endl;
//}
//class Exam : public Student
//{
//protected:
//    float maths;
//    float physics;
//
//public:
//    void set_marks(float, float);
//    void get_marks(void);
//};
//
//void Exam ::set_marks(float m1, float m2)
//{
//    maths = m1;
//    physics = m2;
//}
//
//void Exam ::get_marks()
//{
//    cout << "The marks obtained in maths are: " << maths << endl;
//    cout << "The marks obtained in physics are: " << physics << endl;
//}
//class Result : public Exam
//{
//    float percentage;
//
//public:
//    void display_results()
//    {
//        get_roll_number();
//        get_marks();
//        cout << "Your result is " << (maths + physics) / 2 << "%" << endl;
//    }
//};
//int main()
//{
//    Result harry;
//    harry.set_roll_number(420);
//    harry.set_marks(94.0, 90.0);
//    harry.display_results();
//    return 0;
//}

//#include<iostream>
//using namespace std;
//class Base1{
//protected:
//    int base1int;
//
//public:
//    void set_base1int(int a)
//    {
//        base1int = a;
//    }
//};
//
//class Base2{
//protected:
//    int base2int;
//
//public:
//    void set_base2int(int a)
//    {
//        base2int = a;
//    }
//};
//
//class Base3{
//protected:
//    int base3int;
//
//public:
//    void set_base3int(int a)
//    {
//        base3int = a;
//    }
//};
//class Derived : public Base1, public Base2, public Base3
//{
//    public:
//        void show(){
//            cout << "The value of Base1 is " << base1int<<endl;
//            cout << "The value of Base2 is " << base2int<<endl;
//            cout << "The value of Base3 is " << base3int<<endl;
//            cout << "The sum of these values is " << base1int + base2int + base3int << endl;
//        }
//};
//int main()
//{
//    Derived harry;
//    harry.set_base1int(25);
//    harry.set_base2int(5);
//    harry.set_base3int(15);
//    harry.show();
//
//    return 0;
//}

////Ambiguity Resolution in Inheritance
//#include<iostream>
//using namespace std;
//class Base1{
//    public:
//        void greet(){
//            cout<<"How are you?"<<endl;
//        }
//};
//class Base2{
//    public:
//        void greet()
//        {
//            cout << "Kaise ho?" << endl;
//        }
//};
//class Derived : public Base1, public Base2{
//   int a;
//   public:
//    void greet(){
//        Base1 :: greet();
//    }
//};
//int main(){
//  // Ambibuity 1
//     Derived d;
//     d.greet();
//    return 0;
//}


////Virtual class
//#include<iostream>
//using namespace std;
//
//class Student{
//    protected:
//        int roll_no;
//    public:
//        void set_number(int a){
//            roll_no = a;
//        }
//        void print_number(void){
//            cout<<"Your roll no is "<< roll_no<<endl;
//        }
//};
//
//class Test :virtual public Student{
//    protected:
//        float maths, physics;
//        public:
//            void set_marks(float m1, float m2){
//                maths = m1;
//                physics = m2;
//            }
//
//            void print_marks(void){
//                cout << "You result is here: "<<endl
//                     << "Maths: "<< maths<<endl
//                     << "Physics: "<< physics<<endl;
//            }
//};
//
//class Sports:virtual public Student{
//    protected:
//        float score;
//    public:
//        void set_score(float sc){
//            score = sc;
//        }
//
//        void print_score(void){
//            cout<<"Your PT score is "<<score<<endl;
//        }
//
//};
//
//class Result : public Test, public Sports{
//    private:
//        float total;
//    public:
//        void display(void){
//            total = maths + physics + score;
//            print_number();
//            print_marks();
//            print_score();
//            cout<< "Your total score is: "<<total<<endl;
//        }
//};
//int main(){
//    Result harry;
//    harry.set_number(4200);
//    harry.set_marks(78.9, 99.5);
//    harry.set_score(9);
//    harry.display();
//    return 0;
//}

//#include<iostream>
//using namespace std;
//class Test
//{
//    int a;
//    int b;
//
//public:
//    Test(int i, int j) : a(i), b(j)
//    {
//        cout << "Constructor executed"<<endl;
//        cout << "Value of a is "<<a<<endl;
//        cout << "Value of b is "<<b<<endl;
//    }
//};
//
//int main()
//{
//    Test t(4, 6);
//
//    return 0;
//}

