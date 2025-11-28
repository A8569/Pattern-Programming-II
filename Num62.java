import java.util.Scanner;

class Num62{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = n - 1;
        int star = 1;
        
      
        for (int i = 1; i <= n; i++) {
              char c ='A';

            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            
            for (int j=1;j<=star;j++) {
          
                 System.out.print(c++ +"   ");
            }
            
            star++;
            space--;  
           
            System.out.println();
        }
    }
}