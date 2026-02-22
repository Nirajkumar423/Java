// import java.util.*;
// class Student{
//     String name;
//     int age;
//     private int balance;

//     Student(String n, int a) {
//         name = n;
//         age = a;
//     }
// }
// public class Classs{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String name=sc.nextLine();
//         int age=sc.nextInt();

//         Student s = new Student(name, age);
//         // s.name = name;
//         // s.age = age;

//         System.out.println(s.name + " " + s.age);
//     }
// }
import java.util.Scanner;
class Car{
    String brand;
    int year;
    Car(String b,int y){
        brand=b;
        year=y;
    }
}
public class Classs{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        Car c1=new Car("BMW",2026);
        System.out.println(c1.brand + " " + c1.year);
        Car c2=new Car("Mercedes",2024);
        System.out.println(c2.brand + " " + c2.year);

    }
}
// import java.util.Scanner;
// class Rectangle{
//     int a;
//     int b;
//     Rectangle(int a, int b){
//         this.a=a;
//         this.b = b;
//     }
//     public int calculateArea(int a,int b){
//         int area=a*b;
//         return area;

//     }
//     public int calculateParametre(int a,int b){
//         int parametre=2*(a+b);
//         return parametre;
//     }
// }

// public class Classs{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         Rectangle r=new Rectangle(a,b);
//         // r.calculateArea(); 
//         // r.calculateParametre();
//         System.out.println(r.calculateArea(r.a,r.b) + " " + r.calculateParametre(r.a,r.b));
//     }
// }
// import java.util.*;
//  class Student{
//     String name;
//     int age;
//     Student(String name,int age){
//         this.name=name;
//         this.age=age;
//     }
     
//  }
//  public class Classs{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String name=sc.nextLine();
//         int age=sc.nextInt();
//         Student s=new Student (name,age);
//         System.out.println(s.name + " " + s.age);
        
//     }
//  }