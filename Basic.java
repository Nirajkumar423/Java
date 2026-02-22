// import java.util.Scanner;

// public class Basic {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int a = sc.nextInt();
// float b = sc.nextFloat();
// sc.nextLine();
// String c = sc.nextLine();

// System.out.println(a);
// System.out.printf("%.2f", b);
// }
// }

// 50.236985
// 50.24
// public class Basic{
// public static void main(String[] args){
// System.out.println("hello world");
// }
// }
// public class Basic {
// public static void main(String[] args){
// System.out.println("*");
// System.out.println("**");
// System.out.println("***")
// }
// }
// public class Basic{
// public static void main(String[] args){
// int a=10;
// int b=25;
// int sum=a+b;
// int sub=b-a;
// int mul=a*b;
// int div=b/a;
// System.out.println(sum);
// System.out.println(sub);
// System.out.println(div);
// System.out.println(mul);

// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args)
// {
// Scanner sc=new Scanner(System.in);
// String name=sc.nextLine();
// System.out.println(name);
// }
// }
// import java.util.*;
// public class Basic {
// public static void main(String[] args)
// {
// Scanner sc=new Scanner(System.in);
// int a=sc.nextInt();
// int b=sc.nextInt();
// int sum=a+b;
// System.out.println(sum);
// }
// }
// import java.util.*;
// public class Basic {
// public static void main(String[] args)
// {
// Scanner sc=new Scanner (System.in);
// int age=sc.nextInt();
// if(age>18){
// System.out.println("Adult");

// }
// else{
// System.out.println("Not adult");
// }
// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args)
// {
// Scanner sc=new Scanner (System.in);
// int num=sc.nextInt();
// if(num%2==0){
// System.out.println("num is even");

// }
// else{
// System.out.println("num is odd");
// }
// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args)
// {
// Scanner sc=new Scanner(System.in);
// int a=sc.nextInt();
// int b=sc.nextInt();
// if(a==b)
// {
// System.out.println(a + " is equal to " + b);

// }
// else if(a>b)
// {
// System.out.println(a + " is greater then "+ b);

// }
// else
// {
// System.out.println(a + " is leser then " + b);
// }
// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args){
// Scanner sc=new Scanner(System.in);
// int button=sc.nextInt();
// if(button==1)
// {
// System.out.println("Hii Sir");
// }
// else if(button==2){
// System.out.println("Hello Sir");
// }
// else if(button==3)
// {
// System.out.println("Namaste");
// }
// else{
// System.out.println("invalid");
// }
// }
// // }
// import java.util.*;
// public class Basic{
// public static void main(String[] args)
// {
// Scanner sc=new Scanner (System.in);
// int button=sc.nextInt();
// switch(button){
// case 1:System.out.println("Hello");
// break;
// case 2:System.out.println("hii");
// break;
// case 3:System.out.println("namaste");
// break;
// default:System.out.println("invalid button");
// }
// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args){
// Scanner sc= new Scanner (System.in);
// int num=sc.nextInt();
// for(int i=1;i<=num;i++){
// if(i%2==0)
// System.out.println(i);
// }

// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args){
// Scanner sc=new Scanner (System.in);
// int num=sc.nextInt();
// for(int i=1;i<=num;i++){
// System.out.print( i );
// }
// }
// }
// import java.util.*;
// public class Basic
// {
// public static void main(String[] args)
// {
// Scanner sc=new Scanner (System.in);
// int num=sc.nextInt();
// if(num<2)
// {
// System.out.println("Num is not prime");
// }
// else
// {
// for(int i=2;i<num;i++)
// {
// if(num%i==0)
// System.out.println("not prime");
// }
// }
// System.out.println("prime");
// }

// }
// import java.util.*;
// public class Basic
// {
// public static void main(String[] args)
// {
// Scanner sc=new Scanner (System.in);
// int num=sc.nextInt();
// int sum=0;
// for(int i=1;i<=num;i++){
// sum=sum+i;
// }
// System.out.println(sum);
// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args){
// Scanner sc=new Scanner (System.in);
// int num=sc.nextInt();
// for(int i=1;i<=10;i++)
// {
// System.out.println(num + "*" + i + "=" + (i*num));
// }
// }

// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args){
// Scanner sc=new Scanner (System.in);
// int a = sc.nextInt();
// boolean b = true;

// for(int i=2; i<a; i++) {
// if(a % i == 0) {
// System.out.println("Not a prime");
// b = false;
// break;
// }
// }

// if(b) System.out.println("Prime");

// }
// }
// import java.util.*;
// public class Basic
// {
// public static void main(String[] args)
// {
// Scanner sc=new Scanner (System.in);
// int n=sc.nextInt();
// int m=sc.nextInt();
// for(int i=1;i<=n;i++)
// {
// for(int j=1;j<=m;j++)
// {
// System.out.print("*");

// }
// System.out.println();
// }
// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args){
// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int m=sc.nextInt();
// for(int i=1;i<=n;i++){
// for(int j=1;j<=m;j++){
// if(i==1 || j==1 || i==n || j==m){
// System.out.print("*");
// }
// else{
// System.out.print(" ");
// }
// }
// System.out.println();
// }
// }
// }
// import java.util.*;
// public class Basic{
// public static void main(String[] args){
// Scanner sc=new Scanner (System.in);
// int n=sc.nextInt();
// int sum=0;
// for(int i=1;i<=n;i++){
// sum = sum + i;
// }
// System.out.println(sum);
// }
// }
