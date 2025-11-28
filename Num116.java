import java.util.Scanner;

class Num116{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n = sc.nextInt();
        printPattern(n);
        
    }

    public static void printPattern(int n) {
        int space = 0; 
        int star = n*2-1;
	

        for (int i = 1; i <= n; i++) {
            int num = 1; 
             
            for (int j = 1; j <= space; j++) {
                System.out.print("   ");
         }
            
         for (int j=1;j<=star;j++) {
            int colMid = (star/2)+1;
            if(j<colMid){
           	 System.out.printf("%-3d",num++);
			
            }else{
                 System.out.printf("%-3d",num--);
              }
          }     
            star-=2;
            space++;  
         System.out.println();
        }
    }
}