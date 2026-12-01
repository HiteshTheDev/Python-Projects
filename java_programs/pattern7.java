public class pattern7 {
    public static void main() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i % 2 == 0) // i = the position of the row (i.e, 1st, 2nd, 3rd,...)
                System.out.print("* ");
                else if (i % 2 != 0) 
                System.out.print(j + " ");
            }
            System.out.println();;
        }
    }
}

/*
1 2 3 4 5
* * * * * 
1 2 3 4 5
* * * * *
1 2 3 4 5
*/