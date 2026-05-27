////Find the maximum number in an array of integers.
//#include<iostream>
//using namespace std;
//int main(){
//    int ar[5];
//    int max;
//    cout<<"Enter the array elements: "<<endl;
//    for(int i=0;i<5;i++){
//        cin>>ar[i];
//    }
//    cout<<"The array elements are: "<<endl;
//    for(int i=0;i<5;i++){
//        cout<<ar[i]<<endl;
//    }
//    for(int i=0;i<5;i++){
//            if(max<ar[i])
//                    max=ar[i];
//    }
//    cout<<"Maximun num is:"<<max;
//return 0;
//}

////Can you find out the sum of the digits of a number?
//#include<iostream>
//using namespace std;
//int main(){
//int a,rem,sum=0;
//cin>>a;
//while(a>0){
//    rem=a%10;
//    sum=sum+rem;
//    a=a/10;
//}
//cout<<sum;
//return 0;
//}

//#include <iostream>
//using namespace std;
//int reverse(int a){
//    int res = 0;
//    while(a!=0){
//        int dig = a%10;
//        res = res*10 + dig;
//        a =a/10;
//    }
//    return res;
//}
//int main() {
//    int a = 1221;
//    int b = reverse(a);
//    if(a == b)
//        cout<<"Palindrome";
//    else
//        cout<<"Not palindrome";
//    return 0;
//}
