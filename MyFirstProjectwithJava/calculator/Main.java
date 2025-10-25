package MyFirstProjectwithJava.calculator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Earned amount:");
        System.out.println("Bubblegum: $202");
        System.out.println("Toffee: $118");
        System.out.println("Ice cream: $2250");
        System.out.println("Milk chocolate: $1680");
        System.out.println("Doughnut: $1075");
        System.out.println("Pancake: $80\n");
        System.out.println("Income: $5405.0");

        Scanner sc = new Scanner(System.in);
        System.out.println("Staff expenses:");
        int staffExpense =  sc.nextInt();
        System.out.println("Other expenses:");
        int otherExpense =  sc.nextInt();

        System.out.println("Net income: $" + (5405 - staffExpense - otherExpense));

        sc.close();
    }
}