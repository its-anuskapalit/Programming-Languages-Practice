
#include <stdio.h>
int main(){

    int n;
    for(n=10;n>0;n--){
        if(n<8)
            break;
        printf("%d",n);
    }
return 0;
}

//#include <stdio.h>
//int main(){
//
//    int n;
//    for(n=10;n>0;n--){
//        if(n%2==1)
//            continue; ////it will terminates the execution of odd no.s
//        printf(" %d",n);
//    }
//return 0;
//}
//
//#include <stdio.h>
//int main(){
//
//    int n=10;
//    Anuska:
//        printf(" %d",n);
//        n=n-1;
//        if(n>0){
//                goto Anuska;
//        }
//
//return 0;
//}

//#include <stdio.h>
//int main(){
//
//    int n=5;
//    Anuska:
//        printf("*");
//        n=n-1;
//        if(n>0){
//                goto Anuska;
//        }
//    int m=5;
//    A:
//        printf("* \n");
//        m=m-1;
//        if(m>0){
//                goto A;
//        }
//
//return 0;
//}

//#include <stdio.h>
//int main(){
//    int n;
//    printf("enter a number: \n");
//    scanf("%d",&n);
//if(n%2==0){
//        goto even;
//}else{
//    goto odd;
//    }
//    even:
//        printf("number is even \n");
//        return 0;
//    odd:
//        printf("number is odd \n");
//}

//#include <stdio.h>
//#include <conio.h>
//int main(){
//
//    char n;
//    n=getch();
//    printf("%c",n);
//return 0;
//}

//#include <stdio.h>
//int main(){
//
//    int a=123;
//    printf("*%06d* \n",a);
//    float b=54.123456f;
//    printf("*%2.3f \n *%3.2f",b,b);
//return 0;
//}

//#include<stdio.h>
//int main()
//{
//    FILE *ptr = NULL;
//    char string[64] = "This content was produced by Tutorial64.c ";
//
////    // ****** Reading a file ******
////     ptr = fopen("myfile.txt", "r");
////     fscanf(ptr, "%s", string);
////     printf("The content of this file has %s\n",string );
//
//    // ****** Writing a file ******
//    ptr = fopen("myfile.txt", "a");
//    fprintf(ptr, "%s", string);
//
//    return 0;
//}

//#include<stdio.h>
//void main()
//{
//    char c,ch;
//    printf("enter character: \n");
//    c=getchar();
//    putchar(c);
//}

//#include<stdio.h>
//#include<conio.h>
//int main(){
//	char ch;
//	printf("press any key to continue \n");
//	ch=getch(); ////see the difference
//	printf("you presed ::   ");
//	putch(ch);
//	char str[30];
//	printf("enter the string \n");
//	gets(str);
//	printf("the entered string is: %s \n",str);
//	puts(str);
//	return 0;
//}

//#include<stdio.h>
//int square(int y); //function prototype
//int main(){
//    int x;
//    for(x=1;x<=10;++x){
//        printf("%d \n",square(x));
//    }puts(" ");
//}
//int square(int y){
//    return y*y;
//}

//#include<stdio.h>
//int square(int y){
//    return y*y;
//}
//int main(){
//    int x;
//    for(x=1;x<=10;++x){
//        printf("%d \n",square(x));
//    }puts(" ");
//}

//#include<stdio.h>
//int main(){
//    int i=7;
//    printf("%d%d%d%d",i++,i,++i,i+1);
//return 0;}

//#include<stdio.h>
//void red(){
//printf("||----------red is working---------|| \n");
//}
//void yellow(){
//printf("||----------yellow is working------|| \n");
//}
//void green(){
//printf("||----------green is working-------|| \n");
//}
//void pink(){
//printf("||----------PINK IS WORKING--------|| \n");
//}
//int me(){
//return 5;}
//int main(){
//red();
//yellow();
//green();
//pink();
//printf("Next function is working and return %d",me());
//return 0;
//}

//#include<stdio.h>
//int cub(int n);
//int main(){
//    int n=5;
//    printf("original num is %d \n",n);//5
//    cub(n);
//    printf("the new value is %d",n);//5
//    //printf("the new value is %d",cub(n));//125
//}
//int cub(int n){
//    return n*n*n;
//}
////int cub(int a){
////    return a*a*a;
////}

//#include<stdio.h>
//    void f1(int a,int b){
//    int c;
//    c=a;a=b;b=c ;
//       }
//    void f2(int *a,int *b){
//    int c;
//    c=*a;
//    *a=*b;
//    *b=c;
//    }
//    int main(){
//    int a=4,b=5,c=6;
//    f1(a,b);
//    f2(&b,&c);
//    printf("%d",c-a-b);//(5-4-6)
//    return 0;
//
//
//}


//     #include <stdio.h>
//    int main()
//    {
//        int i = 3;
//        int l = i / -2;
//        int k = i % -2;
//        printf("%d %d\n", l, k);
//        return 0;
//    }
//    #include <stdio.h>
//    int main()
//    {
//        int i = -3;
//        int k = i % 2;
//        printf("%d\n", k);
//        return 0;
//    }

//#include<stdio.h>
// int f(int n);
//int main()
//{
//    int n=10;
//     printf("%d",f(n));
//}
//int f(int n)
//{
//    if(n>0)
//        return(n+f(n-2));
//}

//#include<stdio.h>
//int main(){
//
//static int i=5;
//if(--i){
//    main();
//    printf("%d",i);
//}
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int x=10;
//    static int y;
//    y=x;
//    if(x==y)
//        printf("equals");
//    else if(x>y)
//        printf("greater");
//    else
//        printf("less");
//return 0;
//}





//#include<stdio.h>
//int f(int n)
//{
//    static int i=1;
//    if(n>=5)
//        return n;
//    n=n+i;
//    i++;
//    return f(n);f
//}
//int main(){
//int k=f(1);
//printf("%d",k);
//}

//#include<stdio.h>
//int main(){
//    int num=10;
//    int flag=1;
//    if(flag==1){
//        num=200;
//    }
//    printf("%d",num);
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[5]={1,2,3,4,5};
//    printf("%d",a[0]);
//    printf("%d",a[1]);
//    printf("%d",a[2]);
//    printf("%d",a[3]);
//    printf("%d\n",a[4]);
//    for(int i=4;i>=0;i--){
//        printf("%d",a[i]);
//    }
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[5];
//    for(int i=0;i<5;i++){
//        scanf("%d",&a[i]);
//    }
//        for(int i=0;i<5;i++){
//        printf("%d",a[i]);
//    }
//    return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[5],b;
//    for(int i=0;i<5;i++){
//        scanf("%d",&a[i]);
//    }
//    printf("enter the value to be find: ");
//    scanf("%d",&b);
//        for(int i=0;i<5;i++){
//                if(a[i]==b){
//                        printf("value %d is present at %d index \n",b,i);
//                }
//        }
//    return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[]={1,2,3,4,5,6,7,8,9,10};
//    int b,up,lp=0,mid=(up+lp)/2;
//    printf("enter the value to be find: ");
//    scanf("%d",&b);
//    for(int i=0;i<11;i++){
//        if(a[up]<b){
//            lp=up+1;
//        }else{
//        up=mid-1;
//        }
//        }
//    }

//#include<stdio.h>
//int main(){
//    int a[]={1,2,4,5,6};
//    printf(" Zeroth element address %u %u %u \n",&a[0],a,&a);
//    for(int i=0;i<5;i++){
//        printf("%u \n",&a[i]);
//    }
//return 0;
//}

//#include<stdio.h>
//int main()
//{
//    int a[5];
//    for(int i=0;i<5;i++){
//        scanf("%d",&a[i]);
//    }
//    printf("enter the index \n");
//    int j;
//    scanf("%d",&j);
//    A:
//        printf("enter the index \n");
//        scanf("%d",&j);
//    if(j>5 || j<0)
//        goto A;
//
//     for(int i=0;i<5;i++){
//        if(i==j)
//            printf("the number %d is at %d \n",i,a[i]);
//    }
//
//return 0;
//}

//#include<stdio.h>
//int main()
//{
//    int a[5];
//    for(int i=0;i<5;i++){
//        scanf("%d",&a[i]);
//    }
//    printf("enter the index");
//    int b=0;
//    while(b<5){
//        printf("enter the index \n");
//        scanf("%d",&b);
//        printf("the value at %d is %d \n",b,a[b]);
//
//    }
//
//
//
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[5],sum=0;
//    for(int i=0;i<5;i++){
//        scanf("%d",&a[i]);
//    }
//    for(int i=0;i<5;i++){
//            sum=sum+a[i];
//    }
//     printf("sum is %d",sum);
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[5],max=0,min;
//    for(int i=0;i<5;i++){
//        scanf("%d",&a[i]);
//    }
//    min=a[0];
//    for(int i=0;i<5;i++){
//            if(max<a[i]){
//                max=a[i];
//            }}
//    for(int i=0;i<5;i++){
//            if(min>a[i]){
//                min=a[i];
//            }
//    }
//     printf("maximum is %d \nminimum is %d",max,min);
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[3][3],i,j;
//    for(i=0;i<3;i++){
//        for(j=0;j<3;j++)
//            {
//            scanf("%d",&a[i][j]);
//            }
//    }
//    printf("the elements are :\n");
//    for(i=0;i<3;i++){
//        for(j=0;j<3;j++){
//            printf("%d",a[i][j]);
//        }
//        printf("\n");
//    }
//return 0;
//}


//#include<stdio.h>
//int main(){
//    int a[3][3],b[3][3],c[3][3];
//    printf("enter the elements for martix a:\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            scanf("%d",&a[i][j]);
//        }
//    }
//    printf("enter the elements for martix b:\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            scanf("%d",&b[i][j]);
//        }
//    }
//     printf("elements for martix C are:\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//                c[i][j]=a[i][j]+b[i][j];
//        }
//    }
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            printf("%d",c[i][j]);
//        }
//        printf("\n");
//    }
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[3][3],b[3][3],c[3][3];
//    printf("enter the elements for martix a:\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            scanf("%d",&a[i][j]);
//        }
//    }
//    printf("martix is :\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            printf("%d",a[i][j]);
//        }
//        printf("\n");
//    }
//    printf("the tanspose is :\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            b[j][i]=a[i][j];
//        }
//    }
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            printf("%d",b[i][j]);
//        }
//           printf("\n");
//    }
//return 0;
//}


//#include<stdio.h>
//int main(){
//    int a[3][3],b[3][3],c[3][3];
//    printf("enter the elements for martix a:\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            scanf("%d",&a[i][j]);
//        }
//    }
//    printf("martix is :\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            printf("%d",a[i][j]);
//        }
//        printf("\n");
//    }
//    printf("the diogaonals is :\n");
//    for(int i=0;i<3;i++){
//        for(int j=0;j<3;j++){
//            if(i==j)
//                printf("%d",a[i][j]);
//        }
//    }
//return 0;
//}

//#include<stdio.h>
//void arr(int);
//int main(){
//    int a[]={1,2,3,4,5};
//    for(int i=0;i<5;i++){
//        arr(a[i]);
//    }
//        return 0;
//    }
//
//void arr(int m){
//    printf("%d",m);
//}

//#include<stdio.h>
//void arr(int *);
//int main(){
//    int a[]={1,2,3,4,5};
//    for(int i=0;i<5;i++){
//        arr(&a[i]);
//    }
//        return 0;
//    }
//
//void arr(int *m){
//    printf("%d",*m);
//}


//#include<stdio.h>
//void arr(int *,int);
//int main(){
//    int a[]={1,2,3,4,5};
//    arr(&a[0],5);
//    return 0;
//    }
//
//void arr(int *m,int n){
//    for(int i=0;i<n;i++){
//            printf("%d",*m);
//    m++;
//}}

////insert
//#include<stdio.h>
//int main(){
//    int a[100];
//    int n;
//    printf("enter the no. of elements:\n");
//    scanf("%d",&n);
//     printf("enter the elements:\n");
//    for(int i=0;i<n;i++){
//        scanf("%d",&a[i]);
//    }
//    int in,num,j=0;
//     printf("enter the index & element n: \n");
//     scanf("%d",&in);
//     scanf("%d",&num);
//     for(int i=n-1;i>=in-1;i--){
//        a[i+1]=a[i];
//     }
//     a[in-1]=num;
//     for(int i=0;i<=n;i++){
//        printf("%d",a[i]);
//    }
//     return 0;
//}

////delete
//#include<stdio.h>
//int main(){
//    int a[100];
//    int n;
//    printf("enter the no. of elements:\n");
//    scanf("%d",&n);
//     printf("enter the elements:\n");
//    for(int i=0;i<n;i++){
//        scanf("%d",&a[i]);
//    }
//    int ask;
//    ask=1;
//    while(ask<3)
//    {
//    printf("ENTER 1 FOR INSERTION 2 FOR DELECTION :\n");
//    scanf("%d",&ask);
//    switch(ask){
//        case 1:
//            int in,num;
//            printf("enter the index & element n: \n");
//            scanf("%d",&in);
//            scanf("%d",&num);
//            for(int i=n-1;i>=in-1;i--){
//                    a[i+1]=a[i];
//                    }
//                    a[in-1]=num;
//                    for(int i=0;i<=n;i++){
//                            printf("%d",a[i]);}
//        break;
//        case 2:
//            int in,num;
//            printf("enter the index \n");
//            scanf("%d",&in);
//            for(int i=in-1;i<n-1;i++){
//                    a[i]=a[i+1];
//            }
//            for(int i=0;i<n-1;i++){
//                    printf("%d",a[i]);
//            }
//        break;
//        default:
//            printf("invalid");
//
//    }}
//
//
//     return 0;
//}


//wap to insert a array inside a array

//#include<stdio.h>
//int main(){
//    int a[100];
//    int hold,i,j,n;
//    printf("enter the value of n: \n");
//    scanf("%d",&n);
//    printf("enter the values of array: \n");
//    for(i=0;i<n;i++){
//     scanf("%d",&a[i]);
//    }
//    printf("Original array: \n");
//    for(i=0;i<n;i++){
//     printf("%d\n",a[i]);
//    }
//    for(i=0;i<n-1;i++){
//        for(j=0;j<n-i-1;j++)
//            {
//            if(a[j]>a[j+1])
//            {
//                hold=a[j];
//                a[j]=a[j+1];
//                a[j+1]=hold;
//            }
//        }
//    }
//    printf("\nSorted array: \n");
//    for(i=0;i<n;i++){
//     printf("%d \n",a[i]);
//    }
//return 0;
//}

//#include<stdio.h>
//int main(){
//    int a[100];
//    int n,mid,la,beg,num,loc=0;
//    printf("enter the value of n: \n");
//    scanf("%d",&n);
//    printf("enter the values of array: \n");
//    for(int i=0;i<n;i++){
//     scanf("%d",&a[i]);
//    }
//    printf("enter the value of searching: \n");
//    scanf("%d",&num);
//    la=n-1;
//    beg=0;
//    while(beg<=la){
//        mid=(la+beg)/2;
//        if(a[mid]==num){
//            printf("element %d is present at %d",num,mid+1);
//            loc=mid+1;
//            break;
//            }
//        if(a[mid]>num){
//                la=mid-1;
//        }
//        if(a[mid]<num){
//            beg=mid+1;
//        }
//    }
//    if(loc==0){
//    printf("element %d is not present",num);}
//
//    return 0;}


//#include<stdio.h>
//struct car{ //declare
//int seats;
//float price;
//char *name; };
//int main()
//{
//    struct car mycar; //define
//    mycar.name="ANUSKA"; //initialized
//    mycar.seats=7;
//    mycar.price=600000000;
//    printf("%s %d %f\n",mycar.name,mycar.seats,mycar.price);
//    return 0;
//}

//#include<stdio.h>
//struct car{ //declare
//int seats;
//float price;
//char name[50]; };
//int main()
//{
//    struct car mycar; //define
//    printf("enter name of car: ");
//    gets(mycar.name);
//    printf("enter price of car: ");
//    scanf("%f",&mycar.price);
//    printf("enter seats of car: ");
//    scanf("%d",&mycar.seats);
//    printf("the details of car are:\n");
//    printf("NAME: %s\nSEATS: %d\nPRICE: %f\n",mycar.name,mycar.seats,mycar.price);
//    return 0;
//}
////wap to take info of 10students using structure and print info
////wap interactive to get info of 10 students .. when press 0 exit...press 1 accept info of students & print info
//typedef use


//#include <stdio.h>
//
//struct student {
//    char name[50];
//    int age;
//    float cgpa;
//};
//
//int main() {
//    struct student students[10];
//    for (int i = 0; i < 10; i++) {
//        printf("Enter name for student %d: ", i+1);
//        scanf("%s", students[i].name);
//        printf("Enter age for student %d: ", i+1);
//        scanf("%d", &students[i].age);
//        printf("Enter GPA for student %d: ", i+1);
//        scanf("%f", &students[i].cgpa);
//    }
//    printf("\nStudent information:\n");
//    for (int i = 0; i < 10; i++) {
//        printf("Name: %s\n", students[i].name);
//        printf("Age: %d\n", students[i].age);
//        printf("GPA: %.2f\n", students[i].cgpa);
//        printf("\n");
//    }
//
//    return 0;
//}
//#include <stdio.h>
//struct Student {
//    char name[50];
//    int age;
//    float cgpa;
//};
//
//int main() {
//    int choice, i;
//    struct Student students[10];
//
//    while (1) {
//        printf("Enter 1 to input data of 10 students or 0 to exit: ");
//        scanf("%d", &choice);
//        if (choice == 0) {
//            break;
//        }
//        else if (choice == 1) {
//            for (i = 0; i < 10; i++) {
//                printf("\nEnter data of student %d\n", i+1);
//                printf("Name: ");
//                scanf("%s", students[i].name);
//                printf("Age: ");
//                scanf("%d", &students[i].age);
//                printf("Marks: ");
//                scanf("%f", &students[i].cgpa);
//            }
//            printf("\nData of 10 students:\n");
//            //printf("Name\tAge\tMarks\n");
//            for (i = 0; i < 10; i++) {
//                printf("%s\t%d\t%.2f\n", students[i].name, students[i].age, students[i].cgpa);
//            }
//        }
//        else {
//            printf("\nInvalid choice!\n");
//        }
//    }
//
//    return 0;
//}

//#include<stdio.h>
//void main()
//{
//    struct time{
//    int second;
//    int minute;
//    int hour;
//    };
//    struct car{
//    int carno;
//    struct time st;
//    };
//    struct car mycar;
//    printf("\n Enter car no. starting time reaching time: ");
//    scanf("%d",&mycar.carno);
//    scanf("%d %d %d",&mycar.st.hour,&mycar.st.minute,&mycar.st.second);
//    printf("\n%d",mycar.carno);
//    printf("\t %d:%d:%d\t",mycar.st.hour,mycar.st.minute,mycar.st.second);
//}


//#include<stdio.h>
//int main()
//{
//    FILE *fp;
//    char ch;
//    fp=fopen("pr1.c","r");
//    while(1){
//        ch=fgetc(fp);
//        if(ch==EOF)
//            break;
//        printf("%c",ch);
//
//    }
//    printf("\n");
//    fclose(fp);
//    return 0;
//}

//#include<stdio.h>
//#include<stdlib.h>
//#include<string.h>
//int main()
//{
//    FILE *fp;
//    char s[80];
//    fp=fopen("POEM.txt","w");
//    if(fp==NULL){
//        puts("Cannot open file");
//        exit(1);
//    }
//    printf("\n enter few lines:\n");
//    while(strlen(gets(s))>0)
//    {
//        fputs(s,fp);
//        fputs("\n",fp);
//    }
//    fclose(fp);
//    return 0;
//}

//#include<stdio.h>
//#include<stdlib.h>
//#include<string.h>
//int main()
//{
//    FILE *fp;
//    char s[80];
//    fp=fopen("POEM.txt","r");
//    if(fp==NULL){
//        puts("Cannot open file");
//        exit(1);
//    }
//    while((fgets(s,79,fp))!=NULL)
//    {
//        printf("%s",s);
//        printf("\n");
//    }
//    fclose(fp);
//    return 0;
//}
//#include<stdio.h>
//#include<stdlib.h>
//#include<conio.h>
//int main()
//{
//    FILE *fp;
//    char another="Y";
//    struct emp{
//    char name[40];
//    int age;
//    float bs;
//    };
//    struct emp e;
//    fp=fopen("Employee.txt","w");
//    if(fp==NULL){
//        puts("cannot open file");
//        exit(1);
//    }
//    while(another=="Y"){
//        printf("\n enter name,age,basic salary: ");
//        scanf("%s%d%f \n",e.name,e.age,e.bs);
//        printf("Add another record(Y/N)");
//        fflush(stdin);
//        another=getche();
//    }
//    fclose(fp);
//    return 0;
//}

//#include<stdio.h>
//#include<stdlib.h>
//int main(){
//{
//    FILE *fp;
//    struct emp{
//    char name[40];
//    int age;
//    float bs;
//    };
//    struct emp e;
//    fp=fopen("Employee.txt","r");
//    if(fp==NULL){
//        puts("Cannot open file");
//        exit(1);
//    }
//    while(fscanf(fp,"%s%d%f",&e.name,&e.age,&e.bs)!=EOF)
//    {
//        printf("%s%d%f \n",e.name,e.age,e.bs);
//    }
//    fclose(fp);
//    return 0;
//}}


//#include <windows.h>    //  header file for gotoxy
//#include <iostream> //header file for standard input output
//COORD coord= {0,0}; // this is global variable
//void gotoxy(int x,int y)
//{
//    coord.X=x;
//    coord.Y=y;
//    SetConsoleCursorPosition(GetStdHandle(STD_OUTPUT_HANDLE),coord);
//}
//
//int main()
//{
//    //calling these function
//    int x;
//    gotoxy(15,5);
//    std::cout<<"1. This is item number one.";
//    gotoxy(15,7);
//    std::cout<<"2. This is item number two.";
//    gotoxy(15,9);
//    std::cout<<"3. This is item number three.";
//    gotoxy(15,11);
//    std::cout<<"4. This is item number four.";
//    gotoxy(15,13);
//    std::cout<<"5. This is item number five.";
//    std::cin>>x;
//    return 0;
//}

//#include<stdio.h>
//#include<stdlib.h>
//int main()
//{
//    int n,roll,*ptr,i;
//    printf("how many students\n");
//    scanf("%d",&n);
//    ptr=(int*)malloc(n*sizeof(int));
//    for(i=0;i<n;i++){
//        printf("enter roll no.\n");
//        scanf("%d",&roll);
//        *(ptr+i)=roll;
//
//    }
//    for(i=0;i<n;i++){
//        printf("%d\n",*(ptr+i));
//    }
//    return 0;
//}

//#include<stdio.h>
//#include<stdlib.h>
//int main()
//{
//    int n,roll,*ptr,i;
//    printf("how many students\n");
//    scanf("%d",&n);
//    ptr=(int*)calloc(n,sizeof(int));
//    for(i=0;i<n;i++){
//        printf("enter roll no.\n");
//        scanf("%d",&roll);
//        *(ptr+i)=roll;
//
//    }
//    for(i=0;i<n;i++){
//        printf("%d\n",*(ptr+i));
//    }
//    return 0;
//}


//#include<stdio.h>
//#include<stdlib.h>
//int main()
//{
//    float *x;
//    int n,i;
//    printf("how many elememts\n");
//    scanf("%d",&n);
//    x=(float*)calloc(n,sizeof(float));
//    if(x!=NULL){
//        printf("data is=\n");
//        for(i=0;i<n;i++)
//            printf("\n x[%d]=%d",i,*(x+i));
//    }
//    else
//        printf("failed");
//return 0;
//}

//#include<stdio.h>
//#include<stdlib.h>
//int main()
//{
//    int m,n,roll,*ptr,i;
//    printf("how many students\n");
//    scanf("%d",&n);
//    ptr=(int*)calloc(n,sizeof(int));
//    for(i=0;i<n;i++){
//        printf("enter roll no.\n");
//        scanf("%d",&roll);
//        *(ptr+i)=roll;
//
//    }
//    printf("enter the increase students\n");
//    scanf("%d",&m);
//    ptr=(int *)realloc(ptr,m*sizeof(int));
//    for(i=n;i<m;i++){
//        printf("enter roll no.\n");
//        scanf("%d",&roll);
//        *(ptr+i)=roll;
//    }
//    for(i=0;i<m;i++){
//        printf("%d\n",*(ptr+i));
//    }
//    free(ptr);//=realloc(ptr,0)
//    printf("%d",*ptr);
//    return 0;
//}

//#include <stdio.h>
//void main()
//{
//    char car[20];
//    printf("enter the name of car:\n ");
//    gets(car);
//    printf(" the name of car:\n %s ",car);
//}

//atternative for gets

//#include<stdio.h>
//#include<string.h>
//int main()
//{
//    char a[20],b[20];
//    printf("enter the name of car:\n ");
//    gets(a);
//    for(int i=0;i<20;i++){
//        b[i]=a[i];
//    }
//    for(int i=0;i<strlen(b);i++){
//        printf("%c",b[i]);
//    }
//    return 0;
//}

//#include <stdlib.h>
//#include <string.h>
//char* copy_String(char s[])
//{
//
//    char *s2, *p1, *p2;
//
//    s2 = (char*)malloc(20);
//    p1 = s;
//    p2 = s2;
//    while (*p1 != '\0') {
//        *p2 = *p1;
//        p1++;
//        p2++;
//    }
//    *p2 = '\0';
//    return s2;
//}
//int main()
//{
//    char s1[20] = "anuska palit";
//    char* s2;
//
//    s2 = copy_String(s1);
//    printf("%s", s2);
//    return 0;
//}


//#include <stdio.h>
//#include <string.h>
//
//void concatenate_string(char* s, char* s1)
//{
//    int i;
//    int j = strlen(s);
//    for (i = 0; s1[i] != '\0'; i++) {
//        s[i + j] = s1[i];
//    }
//    s[i + j] = '\0';
//    return;
//}
//int main()
//{
//    char s[50], s1[50];
//    printf("Enter the first  string: ");
//    gets(s);
//    printf("Enter the second string: ");
//    gets(s1);
//    concatenate_string(s, s1);
//    printf("Concatenated String is: '%s'\n", s);
//    return 0;
//}

//#include <stdio.h>
//int compare(char[],char[]);
//int main()
//{
//   char str1[20];
//   char str2[20];
//   printf("Enter the first string : ");
//   scanf("%s",str1);
//   printf("Enter the second string : ");
//   scanf("%s",str2);
//   int c= compare(str1,str2);
//   if(c==0)
//   printf("strings are same");
//   else
//   printf("strings are not same");
//
//    return 0;
//}
//int compare(char a[],char b[])
//{
//    int flag=0,i=0;
//    while(a[i]!='\0' &&b[i]!='\0')
//    {
//       if(a[i]!=b[i])
//       {
//           flag=1;
//           break;
//       }
//       i++;
//    }
//    if(flag==0)
//    return 0;
//    else
//    return 1;
//}

//#include<stdio.h>
//int main()
//{
//  int i;
//  char a[100];
//  printf("Enter the Sentence: \n");
//  gets(a);
//  printf("New Sentence: \n");
//  if(a[0]>=97&&a[0]<=122)
//  {
//    a[0]-=32;
//  }
//  for(i=1;a[i]!='\0';i++)
//  {
//    if(a[i-1]==32)
//    {
//        if(a[i]>=97 &&a[i]<=122)
//        {
//           a[i]-=32;
//        }
//    }
//  }
//  puts(a);
//  return 0;
//}

