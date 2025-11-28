import java.util.Scanner;

class Num46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = n - 1;
        int star = 1;
        int ascii = (n * (n + 1) / 2) + 64;

        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= space; j++) {
                System.out.print("\t");
            }

            
            for (int j = 1; j <= star; j++) {
                System.out.print((char)(ascii--)+"\t");
            }

            
            space--;
            star++;
             
            System.out.println();
        }
    }
}