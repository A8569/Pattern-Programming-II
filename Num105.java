import java.util.Scanner;

class Num105{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = 0;
        int star = n;
	 int c = 'E'; 

        for (int i = 1; i <= n; i++) {
	       
             
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            
            for (int j=1;j<=star;j++) {
            System.out.print((char)(c)+"    ");
			
            }
            c--;
            star--;
            space++;  
            System.out.println();
        }
    }
}