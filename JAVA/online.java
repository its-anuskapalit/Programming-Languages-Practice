////Day 0
//public class online {
//    public static void main(String args[]){
//        System.out.println("Hello world");
//    }
//}

////Day 1
//class online{
//    public static void main(String args[]){
//        int num=5;
//        System.out.println(num);
//        int num1=5;
//        int num2=10;
//        System.out.println(num1+num2);
//        float num3= 10.5f;
//        byte num4=22;
//        Boolean val=true;
//        long num5=1111111111111111111L;
//        double num6=9999999d;
//        System.out.println(num3);
//    }
//}
///*
//datatypes::
//primitives: Bool(T/F) char('') Integer(int-4byte,long-8,short-2,byte-1(8bits) floating point(float,double,-128<->127)
//non-primitives:: array class String
// */

////Day 2
////typecasting
////Widening Casting (automatically) - converting a smaller type to a larger type size. byte -> short -> char -> int -> long -> float -> double.
////Narrowing Casting (manually) - converting a larger type to a smaller size type. double -> float -> long -> int -> char -> short -> byte.
////java has unicode not ascii
//class online{
//    public static void main(String args[]){
//        int num1=5;
//        double num2=num1; ////automatically
//        System.out.println(num2);
//        double num3=15.5;
//        int num4=(int)num3; //manually
//        System.out.println(num4);
//
//    }
//}

////Day 3
////+ - * / %
////a=a+1 a+=1 a++
//class lpu{
//    public static void main(String args[]){
//        int num1=5;
//        double num2=10.5;
//        System.out.println("The sum is: "+(num1+num2));
//        System.out.println("The diiference is: "+(num1-num2));
//        System.out.println("The product is: "+(num1*num2));
//        System.out.println("The division is: "+(num1/num2));
//        System.out.println("The modulus is: "+(num1%num2));
//    }
//}
//
//import java.util.*;
//class lpu {
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter age: ");
//        int age;
//        age = sc.nextInt();
//        if (age >= 18 && age <= 60) {
//            System.out.println("can skydrive.");
//        } else {
//            System.out.println("can not skydrive.");
//        }
//    }
//}

////Day 4
//public class online{
//    public static  void main(String args[]){
//        for (int i=0;i<5;i++){
//            for(int j=0;j<i;j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//    }
//}
//
//public class online{
//    public static  void main(String args[]){
//        for (int i=5;i>0;i--){
//            for(int j=0;j<i;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}
//public class online{
//    public static  void main(String args[]){
//        for (int i=0;i<5;i++){
//            for(int j=0;j<i;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}
//public class online{
//    public static  void main(String args[]){
//        for (int i=0;i<4;i++){
//            for(int j=0;j<4;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}

//Day 5
// ARRAYS: collection of values of same datatype
//public class online{
//    public  static  void main(String args[]){
//       int a[]={1,5,9,6,7,4,5,6};
//       for(int i=0;i< a.length;i++) {
//           System.out.println(a[i]);
//       }
//       //or
//        for(int values: a){
//            System.out.println(values);
//        }
//       int arr[]=new int[5];
//       arr[0]=10;
//       arr[4]=100;
//       System.out.println(arr[0]+arr[4]);
//
//    }
//}

//public class online{
//    public  static  void main(String args[]){
//        int roll[]={1,2,3,4,5,6,7,8,9,10};
//        for(int i=0;i< roll.length;i++) {
//            if (roll[i] % 2 == 0) {
//                System.out.println(roll[i]);
//            }
//        }
//    }
//}


//public class online{
//    public  static  void main(String args[]){
//        float arr[]={1.2f,5.6f,4.5f,1.3f,1.6f};
//        float sum=0.0f;
//        for(int i=0;i< arr.length;i++) {
//            sum = sum + arr[i];
//        }
//        System.out.println(sum);
//    }
//}


//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr.length; j++) {
//
//                System.out.print(arr[i][j]);
//            }
//        }
//    }
//}

//DAY 6
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{1, 2, 3,4}, {4, 5, 6,4}, {7, 8, 9,4}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}


//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                if (i == 0 || i == arr.length - 1) {
//                    System.out.print(arr[i][j] + " ");
//                }
//
//            }
//            System.out.println();
//        }
//    }
//}


////PRINT BORDER ELEMENTS
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                if (i == 0 || i == arr.length - 1 || j == 0 || j == arr.length - 1) {
//                    System.out.print(arr[i][j]);
//                }
//                else {
//                    System.out.print(" ");
//                }
//            }
//                System.out.println();
//
//        }
//    }
//}

////DAY7
/*1
45
789*/
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                if (i>=j) {
//                    System.out.print(arr[i][j]);
//                }
//                else {
//                    System.out.print(" ");
//                }
//            }
//                System.out.println();
//
//        }
//    }
//}

////EVEN
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                if (arr[i][j]%2==0) {
//                    System.out.print(arr[i][j]);
//                }
//                else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//
//        }
//    }
//}

////REPLACE NEGATIVE NUBERS WITH ZEROS
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{3, -5, 9}, {-1, 2, 7}, {-8, -7, 1}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                if (0>arr[i][j]) {
//                    arr[i][j]=0;
//
//        }
//    }
//}
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}

////sum of each row
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{3, -5, 9}, {-1, 2, 7}, {-8, -7, 1}};
//        int sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                sum = sum + arr[i][j];
//            }
//            System.out.println("Sum:" + sum);
//            sum = 0;
//        }
//    }
//}

////sum of each column
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{3, -5, 9}, {-1, 2, 7}, {-8, -7, 1}};
//        int sum = 0;
//        for (int j = 0; j < arr[0].length; j++) {
//            for (int i = 0; i < arr.length; i++) {
//                sum = sum + arr[i][j];
//            }
//            System.out.println("Sum:" + sum);
//            sum = 0;
//        }
//    }
//}

////min
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{3, -5, 9}, {-1, 2, 7}, {-8, -7, 1}};
//        int min=arr[0][0];
//        for (int i = 0; i < arr[0].length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//
//                if (min > arr[i][j]) {
//                    min=arr[i][j];
//                }
//
//                }
//            }
//        System.out.println(min);
//        }
//    }


////mini of each row
//public class online {
//    public static void main(String args[]) {
//        int arr[][] = {{3, -5, 9}, {-1, 2, 7}, {-8, -7, 1}};
//        for (int i = 0; i < arr.length; i++) {
//            int m = arr[i][0];
//            for (int j = 0; j < arr[0].length; j++) {
//                if (m > arr[i][j]) {
//                    m=arr[i][j];
//
//                }
//            }
//            System.out.println(m);
//        }
//    }
//}

////JAGGED ARRAY
//public class online {
//    public static void main(String args[]) {
//        int a1[][] = new int[3][];
//        /*a1[0]=new int[4];
//        a1[1]=new int[2];
//        a1[2]=new int[3];*/
//        int arr[][] = {{1, 2, 3, 4}, {5, 6}, {7, 8, 9}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j]);
//
//            }
//            System.out.println();
//
//        }
//    }
//}

//======================================OOPS==========================================================
//DAY8

/*OBJECTS:: Attributes+Behaviour
PHONE_Attributes =company, color,RAM
PHONE_Behaviour= auto discount, record
CLASS(a blueprint for object)
 */
//class Add{
//    public static void addition(int a,int b){
//        System.out.println(a+b);
//    }
//    public static double addition(double a,double b){
//        return (a+b);
//    }
//    public static int addition(int a,int b,int c){
//        return (a+b+c);
//    }
//}
//class online{
//    public  static void main(String args[]){
//        int a=5;
//        int b=10;
//        System.out.println(a+b);
//        Add ob= new Add();
//        ob.addition(4,5);
//        System.out.println(ob.addition(4.5,5.6));
//        System.out.println(ob.addition(4,5, 6));
//
//    }
//}

////DAY9
////ENCAPSULATION
//
//class Account{
//    private String accname="Anuska";
//    private int number=123456789;
//    private int balance=500;
//    public int get(){
//        return balance;
//    }
//
//    public int getNumber() {
//        return number;
//    }
//    public void setNumber(int number) {
//        this.number = number;
//    }
//
//    public String getName(){
//        return accname;
//    }
//    public void setName(String n){
//         accname=n;
//    }
//    public void setBalance(int val){
//        balance=val;
//
//    }
//}
//class online{
//    public static void main(String args[]){
//        Account ob=new Account();
//        System.out.println("OLD name: "+ob.getName());
//        ob.setName("Polly");
//        System.out.println("NEW name: "+ob.getName());
//        System.out.println("OLD balance: "+ob.get());
//        ob.setBalance(800);
//        System.out.println("NEW balance: "+ob.get());
//
//
//    }
//}




//DAY 10
//class Student{
//    private String name;
//    private int rollNumber;
//    private int marks;
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getRollNumber() {
//        return rollNumber;
//    }
//
//    public int getMarks() {
//        return marks;
//    }
//
//    public void setMarks(int marks) {
//        this.marks = marks;
//    }
//
//    public void setRollNumber(int rollNumber) {
//        this.rollNumber = rollNumber;
//    }
//}
//class online{
//    public static void main(String args[]){
//
//    }
//}
//class Student{
//    public String name;
//    public int id;
//    public static String uniName;
//
//    public void output(){
//        System.out.println("Name : " + name + " ID : " + id + " university : " + uniName);
//    }
//}
//
//
//class online{
//    public static void main(String args[]){
//        Student s1 = new Student();
//        s1.name = "Aanand";
//        s1.id = 1;
//        s1.uniName = "LPU";
//
//        Student s2 = new Student();
//        s2.name = "Azhar";
//        s2.id = 2;
//        s2.uniName = "LPU";
//
//        s1.output();
//        s2.output();
//    }
//}


//DAY 11
//class Person{
//
//    public String name;
//    public int age;
//    public int number;
//
//    public Person(){
//        System.out.println("From Constructor method");
//        name = "Hello";
//        age = 20;
//    }
//    //parameterized constructor
//    public Person(String name, int age){
//        this.name = name;
//        this.age = age;
//    }
//    public Person(String name, int age,int number){
//        this.name = name;
//        this.age = age;
//        this.number= number;
//    }
//    public Person(Person p){
//        this.name=p.name;
//        this.age=p.age;
//        this.number=p.number;
//    }
//
//}
//
//class online{
//    public static void main(String a[]){
//        //Constructors
//        Person p1 = new Person("Anuska",5);
//        Person p2 = new Person();
//        Person p3 = new Person("Polly",22,123);
//        Person p4=new Person(p3);
//        System.out.println(p1.age);
//        System.out.println(p2.age);
//        System.out.println(p3.age + p3.name+ p3.number);
//        System.out.println(p4.age + p4.name+ p4.number);
//
//    }
//class Car {
//    private String color;
//    private String model;
//    private int year;
//    private boolean rentalStatus;
//    public Car(String color, String model, int year) {
//        this.color = color;
//        this.model = model;
//        this.year = year;
//        this.rentalStatus = false; }
//
//    public String getColor() {
//        return color;
//    }
//
//    public String getModel() {
//        return model;
//    }
//
//    public int getYear() {
//        return year;
//    }
//
//    public boolean isRented() {
//        return rentalStatus;
//    }
//    public void rentCar() {
//        rentalStatus = true;
//    }
//    public void returnCar() {
//        rentalStatus = false;
//    }
//}
//public class online{
//    public static void main(String[] args) {
//        Car car1 = new Car("Red", "Toyota Camry", 2020);
//        Car car2 = new Car("Blue", "Honda Accord", 2019);
//        car1.rentCar();
//        System.out.println("Car 1 Details:");
//        System.out.println(car1.getColor());
//        System.out.println(car1.getModel());
//        System.out.println(car1.getYear());
//        System.out.println(car1.isRented());
//
//        System.out.println();
//
//        System.out.println("Car 2 Details:");
//        System.out.println( car2.getColor());
//        System.out.println(car2.getModel());
//        System.out.println(car2.getYear());
//        System.out.println(car2.isRented() );
//    }
//}

////STRINGS
//class online{
//    public static void main(String []args){
//        char data[] = {'a', 'b', 'c'};
//        String str = new String(data);
//        System.out.println(str);
//        String name="hello";
//        System.out.println(name);
//
//    }
//}
//import java.util.Scanner;
//
//public class online {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int T = scanner.nextInt(); // Number of test cases
//
//        for (int i = 0; i < T; i++) {
//            int O = scanner.nextInt(); // Number of Orchids
//            int A = scanner.nextInt(); // Number of Azaleas
//
//            int minSKFA;
//            if (O == 0 || A == 0) {
//                minSKFA = Math.max(O, A); // If one of the types is zero, just arrange the other type
//            } else {
//                minSKFA = Math.abs(O - A); // Otherwise, take the absolute difference
//            }
//
//            System.out.println(minSKFA);
//        }
//
//        scanner.close();
//    }
//}

//DAY 14
/*Single inheritance: A subclass inherits from only one superclass.
Multilevel inheritance: A subclass inherits from a superclass, and then another subclass inherits from that subclass.
Hierarchical inheritance: Multiple subclasses inherit from a single superclass.
Multiple inheritance (not directly supported in Java): A subclass inherits from multiple superclasses. This can be simulated using interfaces in Java.*/
//==============SINGLE=====================
//class Animal{
//    //protected can acess private cannot
//    protected void eat(){
//        System.out.println("I can eat");
//    }
//
//}
//class Dog extends Animal{
//    void bark(){
//        System.out.println("I can bark");
//    }
//
//}
//class online{
//    public  static  void  main(String args[]){
//        Dog ob=new Dog();
//        ob.bark();
//        ob.eat();
//    }
//}
////=============MULTILEVEL================
//class Animal{
//    //protected can acess private cannot
//    protected void eat(){
//        System.out.println("I can eat");
//    }
//
//}
//class Dog extends Animal{
//    void bark(){
//        System.out.println("I can bark");
//    }
//
//}
//class babyDog extends Dog{
//    void weep(){
//        System.out.println("I can weep");
//    }
//}
//class online{
//    public  static  void  main(String args[]){
//        babyDog ob=new babyDog();
//        ob.weep();
//        ob.bark();
//        ob.eat();
//    }
//}
////=============HIERARCHICAL================
//class Animal{
//    //protected can acess private cannot
//    protected void eat(){
//        System.out.println("I can eat");
//    }
//
//}
//class Dog extends Animal{
//    void bark(){
//        System.out.println("I can bark");
//    }
//
//}
//class Tiger extends Animal{
//    void roar(){
//        System.out.println("I can roar");
//    }
//}
//class online{
//    public  static  void  main(String args[]){
//        Tiger ob=new Tiger();
//        ob.roar();
//        ob.eat();
//        Dog obj=new Dog();
//        obj.bark();;
//        obj.eat();
//    }
//}

//Day15
//=============AGGREGATION===============

//class Address {
//    String city;
//    String state;
//
//    public Address(String city, String state) {
//        this.city = city;
//        this.state = state;
//    }
//}
//    class Student{
//        String name;
//        int id;
//        Address address;
//        public  Student(String name,int id,Address address){
//            this.name=name;
//            this.id=id;
//            this.address=address;
//        }
//        void display(){
//            System.out.println("NAME IS: "+name+", ID IS: "+id+", ADDRESS (city & state): "+address.city+" "+ address.state);
//        }
//    }
//
//
//class online {
//    public static void main(String args[]) {
//        Address a1=new Address("Kolkata","West Bengal");
//        Student s1=new Student("POlly",1,a1);
//        s1.display();
//
//    }
//}

 /*Create a program to manage different types of vehicles in a transportation system. Each vehicle has a unique identification number and a maximum speed. Vehicles can be of different types such as cars, trucks, and bicycles.

 Cars have an additional attribute: the number of passengers it can carry.
 Trucks have an additional attribute: the maximum weight they can carry.
 Bicycles do not have any additional attributes.
 Implement the following functionalities:

 Create a superclass named "Vehicle" with attributes:
 identificationNumber (String)
 maxSpeed (double)
 Create subclasses named "Car", "Truck", and "Bicycle" inheriting from the "Vehicle" superclass.
 For each subclass, implement a constructor that initializes the attributes along with appropriate getters and setters.
 Implement a method in each subclass to display the details of the vehicle.
 In the main class, create instances of each type of vehicle and demonstrate inheritance by calling methods from the superclass and subclasses.*/
//class Vehicle {
//    String id;
//    double maxSpeed;
//
//    public Vehicle(String id, double maxSpeed) {
//        this.id= id;
//        this.maxSpeed = maxSpeed;
//    }
//
//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public double getMaxSpeed() {
//        return maxSpeed;
//    }
//
//    public void setMaxSpeed(double maxSpeed) {
//        this.maxSpeed = maxSpeed;
//    }
//
//    public void displayDetails() {
//        System.out.println("Identification Number: " + id);
//        System.out.println("Maximum Speed: " + maxSpeed);
//    }
//}
//
//class Car extends Vehicle {
//    private int n;
//
//    public Car(String id, double maxSpeed, int n) {
//        super(id, maxSpeed);
//        this.n = n;
//    }
//
//    public int getN() {
//        return n;
//    }
//
//    public void setN(int n) {
//        this.n= n;
//    }
//
//    @Override
//    public void displayDetails() {
//        System.out.println("Identification Number: " + getId());
//        System.out.println("Maximum Speed: " + getMaxSpeed());
//        System.out.println("Number of Passengers: " + n);
//    }
//}
//
//class Truck extends Vehicle {
//    private double maxWeight;
//
//    public Truck(String id, double maxSpeed, double maxWeight) {
//        super(id, maxSpeed);
//        this.maxWeight = maxWeight;
//    }
//
//    public double getMaxWeight() {
//        return maxWeight;
//    }
//
//    public void setMaxWeight(double maxWeight) {
//        this.maxWeight = maxWeight;
//    }
//
//    @Override
//    public void displayDetails() {
//        System.out.println("Identification Number: " + getId());
//        System.out.println("Maximum Speed: " + getMaxSpeed());
//        System.out.println("Maximum Weight: " + maxWeight);
//    }
//}
//
//class Bicycle extends Vehicle {
//    public Bicycle(String id, double maxSpeed) {
//        super(id, maxSpeed);
//    }
//
//    @Override
//    public void displayDetails() {
//        System.out.println("Identification Number: " + getId());
//        System.out.println("Maximum Speed: " + getMaxSpeed());
//    }
//}
//
//public class online {
//    public static void main(String[] args) {
//        Car car = new Car("C-123", 200.0, 5);
//        Truck truck = new Truck("T-456", 150.0, 5000.0);
//        Bicycle bicycle = new Bicycle("B-789", 30.0);
//
//        System.out.println("Car Details:");
//        car.displayDetails();
//        System.out.println();
//
//        System.out.println("Truck Details:");
//        truck.displayDetails();
//        System.out.println();
//
//        System.out.println("Bicycle Details:");
//        bicycle.displayDetails();
//        System.out.println();
//    }
//}

//Day 16

//class Calculate{
//    int a;
//    Calculate(int n){
//        a=n;
//    }
//    void area(){
//        int area=a*a;
//        System.out.println(("Area is:"+area));
//    }
//    void peri(){
//        int p=a*4;
//        System.out.println(("Perimenter is:"+p));
//    }
//}
//
//class online{
//    public static void main(String args[]){
////        Calculate c1=new Calculate(5);
////        c1.area();
////        c1.peri();
//        new Calculate(5).area();
//        new Calculate(5).peri();//anomalous object
//
//    }
//
//}


////instanceof is use to check if the object is an object of a particular class or not
//class online{
//    public static void main(String args[]){
//        String name="hello";
//        boolean a= name instanceof String;
//        System.out.println(a);
//        online obj=new online();
//        boolean b=obj instanceof online;
//        System.out.println(b);
//
//    }
//}

//class Animal{
//
//}
//class Dog extends Animal{
//
//}
//class online{
//    public static void main(String args[]){
//       Dog d1=new Dog();
//       boolean b= d1 instanceof Animal; //true for both Animal Dog
//       System.out.println(b);
//    }
//}

//===========POLYMORPHISM(many+forms)=================

//Day 18
////==============ABSTRACTION=====================
//
//abstract class Animal {
//    abstract void eat();
//    abstract void sleep();
//}
//
//class Lion extends Animal {
//    void eat() {
//        System.out.println("Lion eats meat");
//    }
//
//    void sleep() {
//        System.out.println("Lion sleeps in grasslands");
//    }
//}
//
//class Tiger extends Animal {
//    void eat() {
//        System.out.println("Tiger eats also meat");
//    }
//    void sleep() {
//        System.out.println("Tiger sleeps in dense forests");
//    }
//}
//
//class Deer extends Animal {
//    void eat() {
//        System.out.println("Deer eats grass");
//    }
//    void sleep() {
//        System.out.println("Deer sleeps in fields");
//    }
//}
//public class online {
//    public static void main(String[] args) {
//        Animal lion = new Lion();
//        lion.eat();
//        lion.sleep();
//        Animal tiger = new Tiger();
//        tiger.eat();
//        tiger.sleep();
//        Animal deer = new Deer();
//        deer.eat();
//        deer.sleep();
//    }
//}

//abstract class Shape {
//    abstract void draw();
//    abstract double calculateArea();
//}
//
//class Circle extends Shape {
//    double radius;
//
//    Circle(double radius) {
//        this.radius = radius;
//    }
//
//    void draw() {
//        System.out.println("Circle");
//    }
//
//    double calculateArea() {
//        return Math.PI * radius * radius;
//    }
//}
//
//class Square extends Shape {
//    double side;
//
//    Square(double side) {
//        this.side = side;
//    }
//
//    void draw() {
//        System.out.println("Square");
//    }
//
//    double calculateArea() {
//        return side * side;
//    }
//}
//
//class Triangle extends Shape {
//    double base;
//    double height;
//
//    Triangle(double base, double height) {
//        this.base = base;
//        this.height = height;
//    }
//    void draw() {
//        System.out.println("Triangle");
//    }
//
//    double calculateArea() {
//        return 0.5 * base * height;
//    }
//}
//
//public class online {
//    public static void main(String[] args) {
//        Shape circle = new Circle(5);
//        circle.draw();
//        System.out.println("Area of Circle: " + circle.calculateArea());
//
//        Shape square = new Square(4);
//        square.draw();
//        System.out.println("Area of Square: " + square.calculateArea());
//
//        Shape triangle = new Triangle(3, 6);
//        triangle.draw();
//        System.out.println("Area of Triangle: " + triangle.calculateArea());
//    }
//}

//
//import java.util.Scanner;
//
////day 19
//class Book {
//    private String title;
//    private String author;
//    private int year;
//    private String publisher;
//    private double cost;
//
//    public Book() {
//        // Default constructor
//    }

//    public Book(String title, String author, int year, String publisher, double cost) {
//        this.title = title;
//        this.author = author;
//        this.year = year;
//        this.publisher = publisher;
//        this.cost = cost;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public String getAuthor() {
//        return author;
//    }
//
//    public void setAuthor(String author) {
//        this.author = author;
//    }
//
//    public int getYear() {
//        return year;
//    }
//
//    public void setYear(int year) {
//        this.year = year;
//    }
//
//    public String getPublisher() {
//        return publisher;
//    }
//
//    public void setPublisher(String publisher) {
//        this.publisher = publisher;
//    }
//
//    public double getCost() {
//        return cost;
//    }
//
//    public void setCost(double cost) {
//        this.cost = cost;
//    }
//}public class online {
//    public static void main(String[] args) {
//        Book book = new Book();
//        Scanner scanner=new Scanner(System.in);
//
//        System.out.print("Enter the title of the book: ");
//        book.setTitle(scanner.nextLine());
//
//        System.out.print("Enter the author of the book: ");
//        book.setAuthor(scanner.nextLine());
//
//        System.out.print("Enter the year of publication: ");
//        book.setYear(scanner.nextInt());
//
//        System.out.print("Enter the publisher of the book: ");
//        book.setPublisher(scanner.nextLine());
//
//        System.out.print("Enter the cost of the book: ");
//        book.setCost(scanner.nextDouble());
//
//        System.out.println("Book details:");
//        System.out.println("Title: " + book.getTitle());
//        System.out.println("Author: " + book.getAuthor());
//        System.out.println("Year of Publication: " + book.getYear());
//        System.out.println("Publisher: " + book.getPublisher());
//        System.out.println("Cost: " + book.getCost());
//    }
//}

//Day20
//interface Food{
//    void eat();
//}
//class Nonveg implements Food{
//    @Override
//    public void eat() {
//        System.out.println("only non veg food");
//    }
//}
//class Veg implements Food{
//    @Override
//    public void eat() {
//        System.out.println("only veg food");
//    }
//}
//class online{
//    public  static void main(String args[]){
//        Food nonvegFood = new Nonveg();
//        nonvegFood.eat();
//
//        Food vegFood = new Veg();
//        vegFood.eat();
//
//
//    }
//}
//@FunctionalInterface
//interface A{
//    void print();
//}
//class B implements A{
//    public  void print(){
//        System.out.println("From print");
//    }
//}
//class online{
//    public  static  void main(String args[]){
//        A obj=new B();
//        obj.print();
//
//    }
//}
//@FunctionalInterface
//interface A{
//    void print();
//}
//
//class online{
//    public  static  void main(String args[]){
//        A obj =() -> {System.out.println("From main"); };
//        obj.print();
//
//    }
//}

//interface A {
//    boolean Prime(int n);
//}
//public class online {
//    public static void main(String[] args) {
//        A obj = (int n) -> {
//            for (int i = 2; i <= Math.sqrt(n); i++) {
//                if (n % i == 0) return false;
//            }
//            return true;
//        };
//
//        int n = 27;
//        if (obj.Prime(n)) {
//            System.out.println(n + " is prime.");
//        } else {
//            System.out.println(n + " is not prime.");
//        }
//    }
//}


//day21
//THREAD
//class Increment{
//    int a;
//
//    synchronized void increment(){
//        a++;
//    }
//}
//class online{
//    public static void main(String args[]) throws InterruptedException{
//
//        Increment inc = new Increment();
//
//        Runnable obj1 = () -> {
//            for(int i = 0; i < 10000; i++){
//                inc.increment();
//            }
//        };
//
//        Runnable obj2 = () -> {
//            for(int i = 0; i < 10000; i++){
//                inc.increment();
//            }
//        };
//        Thread t1 = new Thread(obj1);
//        Thread t2 = new Thread(obj2);
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println(inc.a);
//    }
//}
//class A implements Runnable{
//    public void run() {
//        for (int i = 0; i < 10; i++) {
//            System.out.println("Task 1");
//            try {
//                Thread.sleep(10); // Pause for 1 second
//            } catch (InterruptedException e) {
//                System.out.println(e);
//            }
//
//        }
//    }
//}
//
//class B implements Runnable{
//    public void run() {
//        for (int i = 0; i < 10; i++) {
//            System.out.println("Task 2");
//            try {
//                Thread.sleep(10); // Pause for 1 second
//            } catch (InterruptedException e) {
//                System.out.println(e);
//            }
//        }
//    }
//}
//class online {
//    public static void main(String args[]) {
//        Runnable ob  = new A();
//        Runnable obj = new B();
//        Thread t1=new Thread(ob);
//        t1.start();
//        Thread t2=new Thread(obj);
//        t2.start();
//
//    }
//}


//day22
//Exception Handling

//class online{
//    public static void main(String args[]){
//       try{
//           int a=2/0;
//       }
//       catch (Exception e){
//           System.out.println(e);
//
//       }
//       System.out.println("Hello");
//    }
//}

//class online{
//    public static void main(String args[]){
//        try{
//            int a=30/0;
//            System.out.println(a);
//        }
//        catch(Exception e){
//            System.out.println(e);
//
//        }
//        finally{
//            System.out.println("From finally block");
//        }
//        System.out.println("At the end");
//    }
//}

//day23
//COLLECTIONS --> frameworks --> Interface & Classes, Its includes other interface like collection interface, Map, Iterator
//COLLECTION IS A INTERFACE --> ROOT INTERFACE OF COLLECTIONS FRAMEWORK HIERARCHY

//day24
//Arraylist -(implements)->List -(extends)->Collection --> root
//we use Arraylist class to implement the functionality of resizable array it automatically adjust capacity tobadd or remove elements from it thus call Dynamic Array.
//import java.util.*;
//class online{
//    public static  void main(String args[]){
//        //ArrayList<int> test = new ArrayList<>();
//        // cannot use primitive datatype
//        ArrayList<Integer> test = new ArrayList<>();
//        for (int i = 1; i <= 5; i++) {
//            test.add(i);
//        }
//        System.out.println("Array 1:" + test);
//
//    }
//}

//import java.util.*;
//class online{
//    public static  void main(String args[]){
//        ArrayList<String>  a1 = new ArrayList<>();
//        a1.add("Mercury");
//        a1.add("Venus");
//        a1.add("Earth");
//        a1.add("Mars");
//        ArrayList<String> a2= (ArrayList<String>)a1.clone();
//            System.out.println(a2);
//        }
//    }


// Create a Java program to manage a list of student names using ArrayList. The program should allow users to add new student names, remove existing student names, and display all student names.
// Your program should include the following methods:
// addStudent(String name): This method adds a new student name to the list.
// removeStudent(String name): This method removes a student name from the list.
// displayAllStudents(): This method displays all the student names stored in the list.
// Write a Java program that implements the above methods and demonstrates their functionality.

//import java.util.ArrayList;
//import java.util.Scanner;
//
// class StudentManager {
//    private ArrayList<String> studentList;
//
//    public StudentManager() {
//        studentList = new ArrayList<>();
//    }
//
//    // Method to add a new student name to the list
//    public void addStudent(String name) {
//        studentList.add(name);
//        System.out.println("Student '" + name + "' added successfully.");
//    }
//
//    // Method to remove a student name from the list
//    public void removeStudent(String name) {
//        if (studentList.remove(name)) {
//            System.out.println("Student '" + name + "' removed successfully.");
//        } else {
//            System.out.println("Student '" + name + "' not found.");
//        }
//    }
//
//    // Method to display all the student names stored in the list
//    public void displayAllStudents() {
//        if (studentList.isEmpty()) {
//            System.out.println("No students in the list.");
//        } else {
//            System.out.println("List of students:");
//            for (String student : studentList) {
//                System.out.println(student);
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        StudentManager manager = new StudentManager();
//
//        while (true) {
//            System.out.println("\nMenu:");
//            System.out.println("1. Add Student");
//            System.out.println("2. Remove Student");
//            System.out.println("3. Display All Students");
//            System.out.println("4. Exit");
//            System.out.print("Enter your choice: ");
//
//            int choice = scanner.nextInt();
//            scanner.nextLine(); // Consume newline character
//
//            switch (choice) {
//                case 1:
//                    System.out.print("Enter student name to add: ");
//                    String addName = scanner.nextLine();
//                    manager.addStudent(addName);
//                    break;
//                case 2:
//                    System.out.print("Enter student name to remove: ");
//                    String removeName = scanner.nextLine();
//                    manager.removeStudent(removeName);
//                    break;
//                case 3:
//                    manager.displayAllStudents();
//                    break;
//                case 4:
//                    System.out.println("Exiting program.");
//                    System.exit(0);
//                default:
//                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
//            }
//        }
//    }
//}




//day25
//SETS (HASH,ENUM, LINKEDHASH, TREE)
//sets cannot contain duplicate elements

//import java.util.HashSet;
//import java.util.Set;
//class online{
//    public static void main(String args[]){
//        Set<Integer> s1 = new HashSet<>();
//        s1.add(1);
//        s1.add(2);
//        System.out.println("Set 1: "+s1);
//        Set<Integer> s2 = new HashSet<>();
//        s2.add(2);
//        s2.add(3);
//        System.out.println("Set 2: "+s2);
//        s2.addAll(s1);
//        System.out.println("Union: "+s2);
//
//
//    }
//}

//capacity -> means number of elements s1 can store(default 16)
//loadfactor -> (default 0.75)

//import java.util.*;
//class online{
//    public static void main(String args[]){
//        Set<Integer> s1 = new HashSet<>(10,0.5F);
//        s1.add(1);
//        s1.add(2);
//        s1.add(3);
//        s1.add(4);
//        System.out.println("Set 1: "+s1);
//        HashSet<Integer> s2=new HashSet<>();
//        s2.add(3);
//        s2.add(4);
//        s2.add(5);
//        System.out.println("Set 2: "+s2);
////        s2.retainAll(s1);
////        System.out.println("Common in Set : "+s2);
//        s2.removeAll(s1);
//        System.out.println(s2);
//
//
//    }
//}

// Suppose you are given two sets of integers, A and B, represented as HashSet objects in Java. You are required to implement a Java program that performs the following operations:

// Calculate the intersection of sets A and B.
// Determine if set A is a subset of set B.
// Calculate the union of sets A and B.
// Your program should include the following methods:

// calculateIntersection(HashSet<Integer> setA, HashSet<Integer> setB): This method takes two HashSet objects setA and setB as input and returns a new HashSet containing the intersection of setA and setB.
// isSubset(HashSet<Integer> setA, HashSet<Integer> setB): This method takes two HashSet objects setA and setB as input and returns true if setA is a subset of setB, otherwise returns false.
// calculateUnion(HashSet<Integer> setA, HashSet<Integer> setB): This method takes two HashSet objects setA and setB as input and returns a new HashSet containing the union of setA and setB.

//import java.util.*;
//
//class Set {
//    public  HashSet<Integer> Intersection(HashSet<Integer> setA, HashSet<Integer> setB) {
//        HashSet<Integer> intersection = new HashSet<>(setA);
//        intersection.retainAll(setB);
//        return intersection;
//    }
//
//    public boolean Subset(HashSet<Integer> setA, HashSet<Integer> setB) {
//        return setB.containsAll(setA);
//    }
//
//    public HashSet<Integer> Union(HashSet<Integer> setA, HashSet<Integer> setB) {
//        HashSet<Integer> union = new HashSet<>(setA);
//        union.addAll(setB);
//        return union;
//    }
//}
//
//    class online {
//        public static void main(String[] args) {
//            Set ob = new Set();
//            HashSet<Integer> s1 = new HashSet<>();
//            s1.add(1);
//            s1.add(2);
//            s1.add(3);
//            s1.add(4);
//            System.out.println("Set 1: " + s1);
//            HashSet<Integer> s2 = new HashSet<>();
//            s2.add(3);
//            s2.add(4);
//            s2.add(5);
//            System.out.println("Set 2: " + s2);
//
//            System.out.println("Intersection " + ob.Intersection(s1, s2));
//            System.out.println("Subset " + ob.Subset(s1, s2));
//            System.out.println("Union " + ob.Union(s1, s2));
//        }
//    }

//day26
//LINKEDLIST(List, Queue and Deque Interface)
//(prev add+data+next add)
//provides doubly-linkedlist
//whenever element is added,prev and next changed

//ARRAYLIST(list)
//stores single value
//provides a resizeable array
//whenever element is added, prev next shift

//import java.util.LinkedList;
//
//class online{
//    public static void main(String args[]){
//        LinkedList<String> ll = new LinkedList<>();
//        ll.add("mercury");
//        ll.add("venus");
//        ll.add("earth");
//        ll.add("mars");
//        System.out.println(ll);
//        ll.add(1,"jupiter");
//        System.out.println(ll);
//    }
//}

//day27

//import java.util.PriorityQueue;
//
//class online{
//    public static void main(String args[]){
//        PriorityQueue<Integer> pq1= new PriorityQueue<>();
//        pq1.add(8);
//        pq1.add(3);
//        pq1.add(1);
//        System.out.println(pq1);
//        pq1.add(4);
//        pq1.add(7);
//        System.out.println(pq1);
//    }
//}

//import  java.util.*;
//class online{
//    public static void main(String args[]){
//        ArrayList<String> list=new ArrayList<>();
//        list.add("a");
//        list.add("a1");
//        list.add("a2");
//        list.add("a3");
//        System.out.println(list);
//        String arr[]=new String[list.size()];
//        list.toArray(arr);
//        for(String item:arr){
//            System.out.println(item);
//        }
//
//    }
//}

//import  java.util.*;
//class online{
//    public static void main(String args[]){
//        String arr[]={"a","a1","a2","a3"};
//        for(String item:arr){
//            System.out.println(item);
//        }
//        ArrayList<String> list=new ArrayList<>(Arrays.asList(arr));
//        System.out.println(list);
//    }
//}

//import java.util.*;
//
//public class online {
//    public static void main(String[] args) {
//        LinkedList<String> list = new LinkedList<>();
//        list.add("a");
//        list.add("a1");
//        list.add("a2");
//        list.add("a3");
//        Collections.shuffle(list);
//        System.out.println(list);
//    }
//}


//import java.util.*;
//
//public class online {
//    public static void main(String[] args) {
//        ArrayList<String> list = new ArrayList<>();
//        list.add("a");
//        list.add("a1");
//        list.add("a2");
//        list.add("a3");
//        list.add("a4");
//        list.add("a5");
//        list.add("a6");
//        System.out.println(list.subList(2, 4));
//    }
//}

//day28
//import java.time.LocalDate;
//class online{
//    public static void main(String args[]){
//        LocalDate id = LocalDate.now();
//        System.out.println(id);
//        LocalDate id2= id.minusDays(2);
//        LocalDate id3= id.plusDays(2);
//        System.out.println(id2);
//        System.out.println(id3);
//    }
//}

//import java.time.LocalDate;
//class online{
//    public static void main(String args[]){
//        LocalDate id = LocalDate.of(2011,04,02);
//        System.out.println(id.isLeapYear());
//    }
//}

//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//
//class online{
//    public static void main(String args[]){
//
//        System.out.println(LocalTime.now());
//        System.out.println(LocalDateTime.now());
//    }
//}


//import java.time.LocalDateTime;
//
//import java.time.format.DateTimeFormatter;
//
//class online{
//    public static void main(String args[]){
//        LocalDateTime defaultdate=LocalDateTime.now();
//        System.out.println("Before: "+defaultdate);
//        DateTimeFormatter custom= DateTimeFormatter.ofPattern("dd/MM/yyyy /E");
//        System.out.println("After: "+defaultdate.format(custom));
//    }
//}


//import java.time.LocalTime;
//import java.time.Duration;
//import java.util.*;
//
//class Online {
//    public static void main(String args[]) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("First time");
//        String st1 = scanner.nextLine();
//
//        System.out.println("Second Time");
//        String st2 = scanner.nextLine();
//
//        LocalTime lt1 = LocalTime.parse(st1);
//        LocalTime lt2 = LocalTime.parse(st2);
//        Duration duration = Duration.between(lt1, lt2);
//        System.out.println("Duration: " + duration);
//    }
//}

//import java.time.ZoneId;
//import java.time.ZonedDateTime;
//import java.time.format.DateTimeFormatter;
//
//public class online {
//    public static void main(String[] args) {
//        ZoneId newYork = ZoneId.of("America/New_York");
//        ZonedDateTime current = ZonedDateTime.now(newYork);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
//        String formattedTime = current.format(formatter);
//        System.out.println(formattedTime);
//    }
//}

//day29
//generics
//class Mygeneric<T>{
//    T data;
//    Mygeneric(T data){
//        this.data=data;
//    }
//    T getdata(){
//        return this.data;
//    }
//}
//class online {
//    public static void main(String args[])
//    {
//        Mygeneric ob=new Mygeneric(5);
//        Mygeneric ob1=new Mygeneric("Hello");
//        System.out.println(ob.getdata());
//        System.out.println(ob1.getdata());
//
//    }
//}

//class Mygeneric<T extends Number>{
//    void print(){
//        System.out.println("hello");
//    }
//}
//class online {
//    public static void main(String args[])
//    {
//        Mygeneric ob=new Mygeneric();
//        ob.print();
//
//    }
//}
//code reuseibility

//day30

//import java.io.File;
//import java.io.IOException;
//
//class LPU{
//    public static void main(String args[]){
//        try{
//            File file = new File("MyFile.txt");
//
//            if(file.createNewFile()){
//                System.out.println("File created successfully");
//            }
//            else{
//                System.out.println("File already exists");
//            }
//        }
//        catch(IOException e){
//            System.out.println(e);
//        }
//    }
//}

//import java.io.File;
//class LPU{
//    public static void main(String args[]){
//        File file = new File("MyFile.txt");
//        if(file.exists()){
//            System.out.println(file.getAbsoluteFile());
//            System.out.println(file.canRead());
//            System.out.println(file.canWrite());
//            System.out.println(file.length());
//        }
//    }
//}

//day31
//import java.util.*;
//
//class Anagram {
//    public static boolean ana(String str1, String str2) {
//        str1 = str1.toLowerCase().replaceAll("\\s", "");
//        str2 = str2.toLowerCase().replaceAll("\\s", "");
//        if (str1.length() != str2.length()) {
//            return false;
//        }
//        char[] charArray1 = str1.toCharArray();
//        char[] charArray2 = str2.toCharArray();
//        Arrays.sort(charArray1);
//        Arrays.sort(charArray2);
//        return Arrays.equals(charArray1, charArray2);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        String str1 = sc.nextLine();
//        String str2 = sc.nextLine();
//
//        if (ana(str1, str2)) {
//            System.out.println("Strings are Anagram");
//        } else {
//            System.out.println("Strings are not Anagram");
//        }
//    }
//}

//public class online {
//    public static void main(String[] args) {
//        int rows = 7;
//        for (int i = 1; i <= rows; i++) {
//            for (int j = 1; j <= rows - i; j++) {
//                System.out.print(" ");
//            }
//            for (int k = 1; k <= 2 * i - 1; k++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//
//        for (int i = rows - 1; i >= 1; i--) {
//            for (int j = 1; j <= rows - i; j++) {
//                System.out.print(" ");
//            }
//            for (int k = 1; k <= 2 * i - 1; k++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}

//class Circle {
//    private double radius;
//
//    public Circle(double radius) {
//        this.radius = radius;
//    }
//
//    public double getRadius() {
//        return radius;
//    }
//
//    public void setRadius(double radius) {
//        this.radius = radius;
//    }
//
//    public double calculateArea() {
//        return Math.PI * radius * radius;
//    }
//
//    public double calculatePerimeter() {
//        return 2 * Math.PI * radius;
//    }
//}
//class online{
//    public static void main(String[] args) {
//        Circle circle = new Circle(5.0);
//        System.out.println("Area of the circle: " + circle.calculateArea());
//        System.out.println("Perimeter of the circle: " + circle.calculatePerimeter());
//    }
//}
//class Mygeneric<T>{
//    T data;
//    Mygeneric(T data){
//        this.data=data;
//    }
//    T getdata(){
//        return this.data;
//    }
//}
//class online {
//    public static void main(String args[])
//    {
//        Mygeneric ob=new Mygeneric(5);
//        Mygeneric ob1=new Mygeneric("Hello");
//        System.out.println(ob.getdata());
//        System.out.println(ob1.getdata());
//
//    }
//}
//class Area<T>{
//     T t;
//    Area(T t){
//        this.t=t;
//    }
//    void calculate(){
//        System.out.println(t);
//    }
//}
//class online{
//    public  static void main(String args[]){
//        Area a=new Area(5);
//        a.calculate();
//        Area a1=new Area(6.6);
//        a1.calculate();
//        Area a3=new Area("annu");
//        a3.calculate();
//    }
//}
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.Iterator;
//import java.util.List;
//
//public class online {
//    public static void main(String[] args) {
//        // Creating a simple ArrayList
//        List<String> arrayList = new ArrayList<>();
//
//        // Adding elements to the ArrayList
//        arrayList.add("Apple");
//        arrayList.add("Banana");
//        arrayList.add("Orange");
//        System.out.println("ArrayList after adding elements: " + arrayList);
//
//        // Getting the size of the ArrayList
//        System.out.println("Size of ArrayList: " + arrayList.size());
//
//        // Accessing elements using get() method
//        System.out.println("Element at index 1: " + arrayList.get(1));
//
//        // Checking if ArrayList contains a certain element
//        System.out.println("Contains 'Banana': " + arrayList.contains("Banana"));
//
//        // Removing an element
//        arrayList.remove("Orange");
//        System.out.println("ArrayList after removing 'Orange': " + arrayList);
//
//        // Iterating over ArrayList using Iterator
//        System.out.print("Iterating over ArrayList using Iterator: ");
//        Iterator<String> iterator = arrayList.iterator();
//        while (iterator.hasNext()) {
//            System.out.print(iterator.next() + " ");
//        }
//        System.out.println();
//
//        // Sorting the ArrayList
//        Collections.sort(arrayList);
//        System.out.println("ArrayList after sorting: " + arrayList);
//
//        // Reversing the ArrayList
//        Collections.reverse(arrayList);
//        System.out.println("ArrayList after reversing: " + arrayList);
//
//        // Clearing the ArrayList
//        arrayList.clear();
//        System.out.println("ArrayList after clearing: " + arrayList);
//
//        // Checking if ArrayList is empty
//        System.out.println("Is ArrayList empty? " + arrayList.isEmpty());
//    }
//}
//import java.util.*;
//
//public class online{
//    public static void main(String[] args) {
//        // Creating a simple TreeSet
//        TreeSet<String> treeSet = new TreeSet<>();
//
//        // Adding elements to the TreeSet
//        treeSet.add("banana");
//        treeSet.add("apple");
//        treeSet.add("orange");
//
//        // Displaying the TreeSet
//        System.out.println("TreeSet: " + treeSet);
//
//        // Using TreeSet functions
//        System.out.println("Size: " + treeSet.size());
//
//        // Getting the first and last elements
//        System.out.println("First element: " + treeSet.first() );
//        System.out.println("Last element: " + treeSet.last());
//
//        // Getting the subset of elements
//        SortedSet<String> subset = treeSet.subSet("banana", "orange");
//        System.out.println("Subset: " + subset);
//
//        // Checking if the TreeSet contains an element
//        System.out.println("Contains 'apple': " + treeSet.contains("apple"));
//        System.out.println("Contains 'grape': " + treeSet.contains("grape"));
//
//        // Removing an element
//        treeSet.remove("apple");
//        System.out.println("After removing 'apple': " + treeSet);
//
//        // Clearing the TreeSet
//        treeSet.clear();
//        System.out.println("After clearing: " + treeSet);
//
//        // Checking if the TreeSet is empty
//        System.out.println("Is empty: " + treeSet.isEmpty());
//    }
//}
//import java.util.*;
//
//public class online {
//    public static void main(String[] args) {
//        // Creating a simple HashMap
//        Map<Integer, String> hashMap = new HashMap<>();
//
//        // Adding elements to the HashMap
//        hashMap.put(1, "One");
//        hashMap.put(2, "Two");
//        hashMap.put(3, "Three");
//
//        // Displaying the HashMap
//        System.out.println("HashMap: " + hashMap);
//
//        // Using HashMap functions
//        System.out.println("Size: " + hashMap.size());
//
//        // Getting the value associated with a key
//        System.out.println("Value associated with key 2: " + hashMap.get(2));
//        System.out.println("Value associated with key 4: " + hashMap.get(4)); // Returns null if key not found
//
//        // Checking if the HashMap contains a key
//        System.out.println("Contains key 1: " + hashMap.containsKey(1));
//        System.out.println("Contains key 4: " + hashMap.containsKey(4));
//
//        // Checking if the HashMap contains a value
//        System.out.println("Contains value 'Two': " + hashMap.containsValue("Two"));
//        System.out.println("Contains value 'Four': " + hashMap.containsValue("Four"));
//
//        // Removing an entry
//        hashMap.remove(3);
//        System.out.println("After removing key 3: " + hashMap);
//
//        // Clearing the HashMap
//        hashMap.clear();
//        System.out.println("After clearing: " + hashMap);
//
//        // Checking if the HashMap is empty
//        System.out.println("Is empty: " + hashMap.isEmpty());
//    }
//}
//import java.util.*;
//
//public class online {
//    public static void main(String[] args) {
//        // Creating a simple Deque
//        Deque<String> deque = new ArrayDeque<>();
//
//        // Adding elements to the front and back of the Deque
//        deque.addFirst("First");
//        deque.addLast("Last");
//        deque.add("Middle"); // Adds to the end by default
//
//        // Displaying the Deque
//        System.out.println("Deque: " + deque);
//
//        // Using Deque functions
//        System.out.println("Size: " + deque.size());
//
//        // Getting the first and last elements
//        System.out.println("First element: " + deque.getFirst());
//        System.out.println("Last element: " + deque.getLast());
//
//        // Removing the first and last elements
//        System.out.println("Removing first element: " + deque.removeFirst());
//        System.out.println("Removing last element: " + deque.removeLast());
//
//        // Displaying the updated Deque
//        System.out.println("Updated Deque: " + deque);
//
//        // Checking if the Deque contains an element
//        System.out.println("Contains 'Middle': " + deque.contains("Middle"));
//        System.out.println("Contains 'First': " + deque.contains("First"));
//
//        // Clearing the Deque
//        deque.clear();
//        System.out.println("After clearing: " + deque);
//
//        // Checking if the Deque is empty
//        System.out.println("Is empty: " + deque.isEmpty());
//    }
//}


//import java.io.*;
//class online {
//    public static void main (String[] args) {
//        int a=5;
//        int b=0;
//        try{
//            System.out.println(a/b);
//        }
//        catch(ArithmeticException e){
//           // e.printStackTrace();
//            System.out.println("hi");
//        }
//    }
//}

