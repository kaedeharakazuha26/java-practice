import java.util.*;

public class Task7{
    int number1;
    int number2;

public int addition(){
return (number1 + number2);
}
public int subtraction(){
return (number1 - number2);
}
public double division(){
return (number1 / number2);
}
public int multiplication(){
return (number1 * number2);
}
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Task7 task7 = new Task7();

    System.out.println("enter first number");
    task7.number1 = scanner.nextInt();

    System.out.println("enter second number");
    task7.number2 = scanner.nextInt();

    System.out.println("addition: "+ task7.addition());
    System.out.println("subtraction: "+ task7.subtraction());
    System.out.println("multiplication: "+ task7.multiplication());
    System.out.println("division: "+ task7.division());

   scanner.close();
}
}