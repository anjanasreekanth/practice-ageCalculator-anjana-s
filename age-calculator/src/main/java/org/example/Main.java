package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner scanner = new Scanner(System.in);

        //prompt user to enter age.
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();

        //calculate years left intil 100
        int difference = 100 - age ;

        //print message
        System.out.println("You have "33+ difference + " years until you turn 100!");

    }
}