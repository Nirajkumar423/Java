import java.util.*;
public class StarPyramid{
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        for (int i = 1; i <= n; i++) {

            // print spaces
            for (int j = 1; j < n; j++) {
                // System.out.print(" ");
            }

            // print stars
            for (int k = 1; k <= ( i - 1); k++) {
                System.out.print("*");
            }

            // new line
            System.out.println();
        }

        for (int i = n; i > 1; i--) {

            // print spaces
            for (int j = 1; j < n; j++) {
                // System.out.print(" ");
            }

            // print stars
            for (int k = 1; k <= ( i - 1); k++) {
                System.out.print("*");
            }

            // new line
            System.out.println();
        }

    }
}