import java.util.Scanner;

class Num32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        sc.close();
    }

    public static void printPattern(int n) {
        
           int star = 1;     

        for (int i = 1; i <= n; i++) {
            
            int num =64+i;
           
            for (int j = 1; j <= star; j++) {
                System.out.print((char) (num--) + "  "); 
            }
            star++;  
            System.out.println();
        }
    }
}

