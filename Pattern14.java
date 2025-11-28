import java.util.Scanner;

class  Pattern14{
   
     public static void main(String[] args){
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter the Rows:");
            int n =sc.nextInt();
            printPattern(n);
     
     }
    public static void printPattern(int n){
          int star =n;          
          for(int i=1;i<=n;i++){
        for(int j=1;j<=star;j++){
           
          System.out.print("* ");		
        }

         star--;
         System.out.println();
      }       
   }
}
