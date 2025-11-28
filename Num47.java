import java.util.Scanner;

class Num47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = n - 1;
        int star = 1;
        int ascii =64+n;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print("\t");
            }
            
            for (int j=1;j<=star;j++) {
                 System.out.print((char)(ascii) + "\t");
            }

            star++;
            space--;
            ascii--;
            System.out.println();
        }
    }
}