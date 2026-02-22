// import java.util.*;
// public class functions{
//     public static void calculatefactorial(int n){
//         int fact=1;
//         for(int i=n;i>0;i--){
//             fact=fact*i;
//         }
//         System.out.println("factorial of a num is " + fact);
//         return;
//     }

//     public static void main(String[] args){
//         Scanner sc=new Scanner (System.in);
//         int n=sc.nextInt();
//         calculatefactorial(n);

//     }
// }
// import java.util.Scanner;
// public class functions{
//     public static void calculateAverage(int a,int b,int c){
//         int sum=a+b+c;
//         int avg=sum/3;
//         System.out.println("average is" + avg);
//         return;

//     }
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int c=sc.nextInt();
//         calculateAverage(a,b,c);
//     }
// }
// import java.util.*;
// public class functions{
//     public static void calculateOddNumsum(int n){
//         int sum=0;
//         for(int i=1;i<=n;i++){
//             if(i%2!=0)
//             sum=sum+i;
//         }
//         System.out.println("Sum of odd num is" + sum);
//         return;
//     }
//     public static void main(String[] args){
//         Scanner sc=new Scanner (System.in);
//         int n=sc.nextInt();
//         calculateOddNumsum(n);

//     }
// }
import java.util.*;

// public static void Calculatemarks(int marks) {

// }

public class functions {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int o = sc.nextInt();
        if (n > m || n > o) {
            System.out.println(n);

        } else if (m > n || m > o) {
            System.out.println(m);
        } else {
            System.out.println(o);
        }
    }
}
