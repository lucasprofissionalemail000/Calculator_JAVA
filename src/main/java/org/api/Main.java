
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    }
}

class calculator {
    public static void main (String[] args){
        Scanner scaner = new Scanner(System.in);
        System.out.println("enter the first number");
        int n_one = scaner.nextInt();
        System.out.println("enter the oparator");
        char operator = scaner.next().charAt(0);
        System.out.println("enter the second number");
        int n_two = scaner.nextInt();
        int result;
        switch (operator) {
            case '+': result = n_one + n_two ;break;
            case '-': result = n_one - n_two ;break;
            case '*': result = n_one * n_two ;break;
            case '/': result = n_one / n_two ;break;
            default:
                System.out.println("invalid operator");
                return;
        }
        System.out.println("the result is: "+result);
    }
}
