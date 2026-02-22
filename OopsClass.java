import java.util.Scanner;

class A {
    int a = 10;
    int b;
    private int c;

    public A() {}
    public A(int a) {
        this.a = a;
    }
    public A(int m, int n) {
        a = m;
        b = n;
    }

    public void setC(int a) {
        c = a;
    }

    public int getC() {
        return c;
    }
}

public class OopsClass{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        A firstObj = new A();
        firstObj.a = 12;
        int c = sc.nextInt();
        firstObj.setC(c);
        System.out.println(firstObj.a + " " + firstObj.b);
        System.out.println(firstObj.getC());
    }
}