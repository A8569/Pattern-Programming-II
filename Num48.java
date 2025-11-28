import java.util.Scanner;

class Num48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = n - 1;

        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= space; j++) {
                System.out.print("\t");
            }

            
            for (int j = i; j >= 1; j--) {
                System.out.print((char)(64 + j) + "\t");
            }

            space--;
            System.out.println();
        }
    }
}