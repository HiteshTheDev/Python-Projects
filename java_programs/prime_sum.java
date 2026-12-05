// accept 10 nos. and print the sum of the prime nos.

import java.util.*;
public class prime_sum {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        int s = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter a no.: ");
            int n = sc.nextInt(), c = 0;
            for (int j = 1; j <= n; j++) {
                if (n%j==0) 
                    c++;
                else
                    continue;
            }
            if (c == 2)
                s += n;
            else
                continue;
        }
        System.out.println("Sum of all the prime nos.: " + s);
        sc.close();
    }
}