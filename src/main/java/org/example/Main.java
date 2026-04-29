package org.example;

import org.example.model.entites.Account;
import org.example.model.exceptions.DomainException;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main() {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter account data: ");
            System.out.print("Number: ");
            int number = sc.nextInt();
            sc.nextLine();
            System.out.print("Holder: ");
            String holder = sc.nextLine();
            System.out.print("Inicial balance: ");
            Double balance = sc.nextDouble();
            System.out.print("Withdraw limit: ");
            Double withdraw = sc.nextDouble();

            Account account = new Account(number, holder, balance, withdraw);

            System.out.print("Enter amount for withdraw: ");
            withdraw = sc.nextDouble();
            account.withdraw(withdraw);

            System.out.println("New balance: " + account.getBalance());


        } catch (InputMismatchException e) {
            System.out.println("Error create account: Number Integer");
        } catch (DomainException e) {
            System.out.println("Error create account: " + e.getMessage());
        }

        sc.close();
    }
}
