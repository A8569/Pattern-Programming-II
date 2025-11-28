import java.util.Scanner;

class Num78{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = n - 1;
        int star = 1; 
	int num = n;
	     

        for (int i = 1; i <= n; i++) {
	      int mid = (star/2)+1;
	      int Localnum = num;	
	      
             
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            
            for (int j=1;j<=star;j++) {
          	if(j<mid){
                 	System.out.print(Localnum++ +" ");
		}
		 else{
			System.out.print(Localnum-- + " ");
			}
            }
	    num--;
            star+=2;
            space--;  
            System.out.println();
        }
    }
}