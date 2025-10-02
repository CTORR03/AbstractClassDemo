package io.github.CTORR03;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Enter a number: ");
        int numb = myObj.nextInt();  // Read user input
        if (numb < 0){
            System.out.println(numb +" is NOT positive");
        } else {
            System.out.println(numb + " is positive");
        }

        if (numb % 2 == 0){
            System.out.println(numb + " is cleanly divisible by 2");
        } else {
            System.out.println(numb + " is NOT cleanly divisible by 2");
        }
        System.out.println(numb + "^2 (squared) = " + numb*numb);


        System.out.println("\nEnter another number: ");
        int numbDos = myObj.nextInt();
        if (numbDos < 0){
            System.out.println(numbDos+" is NOT positive");
        } else {
            System.out.println(numbDos + " is positive");
        }

        if (numbDos % 2 == 0){
            System.out.println(numbDos + " is cleanly divisible by 2");
        } else {
            System.out.println(numbDos + " is NOT cleanly divisible by 2");
        }
        System.out.println(numbDos + "^2 (squared) = " + numbDos*numbDos + "\n");

        System.out.println(numb + " + " + numbDos + " = " + (numb+numbDos));
        System.out.println(numb + " - " + numbDos + " = " + (numb-numbDos));
        System.out.println(numb + " * " + numbDos + " = " + (numb*numbDos));
        if (numbDos == 0) {
            System.out.println("!---Cannot divide by zero---!");
        } else {
            System.out.println(numb + " / " + numbDos + " = " + (numb / numbDos) + " mod = " + (numb % numbDos));
        }
    }
}