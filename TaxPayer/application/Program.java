package application;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;
import entities.Company;
import entities.Individual;
import entities.TaxPayer;

public class Program {

    public static void main(String agrs[]) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<TaxPayer> payers = new ArrayList<>();

        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            sc.nextLine();
            System.out.print("TAX payer #" + i + " data:");
            System.out.print("Individual or company (i/c)? ");
            char ch = sc.nextLine().charAt(0);
            System.out.print("NAME: ");
            String name = sc.nextLine();
            System.out.print("Anual income: ");
            Double income = sc.nextDouble();
            if (ch == 'i') {
                System.out.print("Health expenditures: ");
                Double health = sc.nextDouble(); 
                payers.add(new Individual(name, income, health));
            }
            else {
                System.out.print("number of employees ");
                int employees = sc.nextInt();
                payers.add(new Company(name, income, employees));
            }
        }

        System.out.println();
        System.out.println("TAXES PAID: ");
        double totalTaxes = 0.0;
        for(TaxPayer taxPayer : payers) {
            double tax = taxPayer.tax();
            System.out.printf("%s: $ %.2f%n", taxPayer.getName(), tax);
            totalTaxes += tax;
        }
        System.out.println();
        System.out.printf("TOTAL TAXES: $ %.2f%n", totalTaxes);
    }
}