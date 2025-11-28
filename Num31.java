import java.util.Scanner;

class Num31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        sc.close();
    }

    public static void printPattern(int n) {
        
           int star = 1;    int num = 64+n; 

        for (int i = 1; i <= n; i++) {
            
            
           
            for (int j = 1; j <= star; j++) {
                System.out.print((char) (num) + "  "); 
            }
            star++;  num--;
            System.out.println();
        }
    }
}

