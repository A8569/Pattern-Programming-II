import java.util.Scanner;

class Num69{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = n - 1;
        int star = 1; 
        int num =1;

        for (int i = 1; i <= n; i++) {
                 
             
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            
            for (int j=1;j<=star;j++) {
          
                 System.out.print(num%2+" ");
            }
            
            star+=2;
            space--;  
            num++;
            System.out.println();
        }
    }
}