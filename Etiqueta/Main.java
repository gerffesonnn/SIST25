package Etiqueta;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Product> products = new ArrayList<>();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Enter the number of products: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nProduct #" + i + " data:");

            char type;

            do {
                System.out.print("Common, used or imported (c/u/i)? ");
                type = sc.next().charAt(0);
            } while (type != 'c' && type != 'u' && type != 'i');

            sc.nextLine();

            String name;
            do {
                System.out.print("Name: ");
                name = sc.nextLine();
            } while (name.trim().isEmpty());

            double price;
            do {
                System.out.print("Price: ");
                price = sc.nextDouble();
            } while (price <= 0);

            if (type == 'i') {

                double customsFee;
                do {
                    System.out.print("Customs fee: ");
                    customsFee = sc.nextDouble();
                } while (customsFee < 0);

                products.add(new ImportedProduct(name, price, customsFee));

            } else if (type == 'u') {

                sc.nextLine();

                System.out.print("Manufacture date (DD/MM/YYYY): ");
                String date = sc.nextLine();

                LocalDate manufactureDate = LocalDate.parse(date, fmt);

                products.add(new UsedProduct(name, price, manufactureDate));

            } else {

                products.add(new Product(name, price));
            }
        }

        System.out.println("\nPRICE TAGS:");

        for (Product p : products) {
            System.out.println(p.priceTag());
        }

        sc.close();
    }
}