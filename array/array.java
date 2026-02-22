import java.util.*;

public class array {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Size of an array");
int size = sc.nextInt();
System.out.println("array is");
int arr[] = new int[size];
int sum = 0;

for (int i = 0; i < size; i++) {
arr[i] = sc.nextInt();
sum = sum + arr[i];
}

// System.out.println(arr.length);
int sum=0;
for(int i=0;i<size;i++){
// System.out.println(arr[i]);
sum=sum+arr[i];

}
System.out.println(sum);
// System.out.println(arr[0] + " " + arr[arr.length-1]);

}
}

import java.util.*;

public class array {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int array[] = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
            if (array[i] < min) {
                min = array[i];
            }
        }
        System.out.println("largest number is :" + max);
        System.out.println("least number is: " + min);
    }
}

