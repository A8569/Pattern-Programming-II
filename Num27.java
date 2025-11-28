import java.util.Scanner;

class  Num27{
   
     public static void main(String[] args){
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter the Rows:");
            int n =sc.nextInt();
            printPattern(n);
     
     }
    public static void printPattern(int n){
        
        int star =1;  char c ='A';

        for (int i = 1; i <= n; i++) {
            
            
            for (int j = 1; j <= star; j++) {
                System.out.print(c++ +"  ");
            }
             
            star++;
            System.out.println();
            
            
         
      }       
   }
}
