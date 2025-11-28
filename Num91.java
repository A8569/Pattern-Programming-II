import java.util.Scanner;

class Num91{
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
              int num = 65;
	      int mid = (star/2)+1;	
	      
             
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            
            for (int j=1;j<=star;j++) {
          	if(j<mid){
                 	System.out.print((char)(num++) +" ");
		}
		 else{
			System.out.print((char)(num--) + " ");
			}
            }
            
            star+=2;
            space--;  
            System.out.println();
        }
    }
}