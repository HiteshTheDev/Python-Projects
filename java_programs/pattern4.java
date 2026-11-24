public class pattern4 {
    public static void main() {
        int start_value = 11;
        for (int i = 1; i <= 5; i++) {
            int row_value = start_value;
            for (int j = 1; j<= i; j++) {
                System.out.print(row_value + " ");
                row_value+=10;
            }
            System.out.println();
            ++start_value;
        }
    }
}

/*
11 
12 22 
13 23 33 
14 24 34 44 
15 25 35 45 55
*/