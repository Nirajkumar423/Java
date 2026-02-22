import java.util.Scanner;

class Emp {
    String name;
    int empId;
    int yoe;
    int salary;

    public Emp(String n, int i, int y, int s) {
        name = n;
        empId = i;
        yoe = y;
        salary = s;
    }

    public void display(String name, int empId, int yoe, int salary) {
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Employee Name : " + name);
        System.out.println("Employee Id : " + empId);
        System.out.println("year of experience : " + yoe);
        System.out.println("salary : " + salary);
    }
}

public class Employee {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] data = new String[4][3];
        
        for(int i=0; i<3; i++) {
            String input = sc.nextLine();
            String[] inputArr = input.split(" ");
            data[i] = inputArr;
        }

        Emp o1 = new Emp(data[0][0], Integer.parseInt(data[0][1]), Integer.parseInt(data[0][2]), Integer.parseInt(data[0][3]));
        Emp o2 = new Emp(data[1][0], Integer.parseInt(data[1][1]), Integer.parseInt(data[1][2]), Integer.parseInt(data[1][3]));
        Emp o3 = new Emp(data[2][0], Integer.parseInt(data[2][1]), Integer.parseInt(data[2][2]), Integer.parseInt(data[2][3]));

        o1.display(o1.name, o1.empId, o1.yoe, o1.salary);
        o2.display(o2.name, o2.empId, o2.yoe, o2.salary);
        o3.display(o3.name, o3.empId, o3.yoe, o3.salary);

        sc.close();
    } 
}