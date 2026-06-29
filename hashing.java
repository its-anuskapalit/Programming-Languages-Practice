////Check if an array is subset of another array
//import java.util.*;
//public class hashing {
//    static boolean isSub(int[] a,int[] b){
//        Set<Integer> A=new HashSet<>();
//        for(int num:a){
//            A.add(num);
//        }
//        for(int num:b){
//            if(!A.contains(num)){
//                return false;
//            }
//        }
//        return true;
//    }
//    public static void main(String[] args){
//        int[] a={11,1,13,21,3,7};
//        int[] b={11,3,7,1};
//        if (isSub(a, b)) {
//            System.out.println("true");
//        }
//        else {
//            System.out.println("false");
//        }
//
//    }
//}
////check if there is pair of numbers in array those sum is target number
//import java.util.*;
//public class hashing {
//    static boolean isSub(int[] a,int b){
//        Set<Integer> A=new HashSet<>();
//        for(int i=0;i<a.length;i++){
//            int c=b-a[i];
//            A.add(a[i]);
//            if(A.contains(c)){
//                return true;
//            }
//        }
//        return false;
//
//    }
//    public static void main(String[] args){
//        int[] a={11,0,13,21,3,7};
//        int b=12;
//        if (isSub(a, b)) {
//            System.out.println("true");
//        }
//        else {
//            System.out.println("false");
//        }
//
//    }
//}

//Find the repeating digit
//import java.util.*;
//public class hashing{
//    public static int sub(int[] a){
//        Set<Integer> A=new HashSet<>();
//        for(int num:a){
//            if(A.contains(num))
//                return num;
//            A.add(num);
//        }
//        return -1;
//    }
//    public static void main(String args[]){
//        int[] a= {1,5,3,4,6,3};
//        System.out.println("The reapted number is : "+sub(a));
//    }
//}

////Check for Disjoint Arrays or Sets
//import java.util.*;
//public class hashing {
//    static boolean isSub(int[] a,int[] b){
//        Set<Integer> A=new HashSet<>();
//        for(int num:a){
//            A.add(num);
//        }
//        for(int num:b){
//            if(A.contains(num)){
//                return false;
//            }
//        }
//        return true;
//    }
//    public static void main(String[] args){
//        int[] a={11,1,13,21,3,7};
//        int[] b={11,3,7,1};
//        int[] c={6,4,5};
//        if (isSub(a, c)) {
//            System.out.println("true");
//        }
//        else {
//            System.out.println("false");
//        }
//    }
//}

////Non-overlapping sum of two sets
//import java.util.*;
//public class hashing {
//    static int isSub(int[] a,int[] b){
//        Set<Integer> A=new HashSet<>();
//        int sum=0;
//        for(int num:a){
//            A.add(num);
//            sum+=num;
//        }
//
//        for(int num:b){
//            if(A.contains(num)){
//                sum-=num;
//            }else{
//                sum+=num;
//            }
//        }
//        return sum;
//    }
//    public static void main(String[] args){
//        int[] a={11,1,13,21,3,7};
//        int[] b={11,3,7,1};
//        int[] c={6,4,5};
//        System.out.println(isSub(a,c));
//
//    }
//}