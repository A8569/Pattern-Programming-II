import java.util.Scanner;

class Num125{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = 0; 
        int star = 2*n-1;
         
        for (int i = 1; i <= n; i++) {
	      int c = 65+8;
              int num =c;
             
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            
            for (int j=1;j<=star;j++) {
            System.out.print((char)(c--)+" ");

			
            }
            
            star-=2;
            space++;  
            System.out.println();
        }
    }
}