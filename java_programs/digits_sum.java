// accpet a no. from the user and print the sum of the first and the last digit of the no.

import java.util.*;
public class digits_sum {
    public static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter a no.: ");
        int n = sc.nextInt(), temp = n, c = 0; 
        while (temp > 0) {
            c++;
            temp/=10;
        }
        int last_digit = n%10, first_digit = n/((int) Math.pow(10.0, (c-1)));
        System.out.println("Sum: " + (last_digit + first_digit));
        sc.close();
    }
}