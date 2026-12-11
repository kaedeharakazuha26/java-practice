import java.util.Scanner;

public class Task4 {

    public void palindrome(){
         Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        
        String input = scanner.nextLine();
        String reversed = new StringBuilder(input).reverse().toString();

         if (input.equals(reversed)) {
            System.out.println("The is a palindrome.");
             } 
          else 
            {
            System.out.println("This is not palindrome.");
             }
        
        scanner.close();

    }
    public static void main(String[] args) {
        Task4 task4 = new Task4();
        task4.palindrome();
     
    }
}
