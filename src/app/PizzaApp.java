package app;

import factory.*;
import model.*;
import service.PriceCalculator;
import Strategy.*;
import util.PizzaConfig;

import java.util.Scanner;

public class PizzaApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PizzaFactory factory = new MenuPizzaFactory();

        System.out.println("Choose your deal:");
        System.out.println("1. Regular");
        System.out.println("2. Student (-10%)");
        System.out.println("3. Happy Hour (-20%)");
        System.out.print("Choice: ");
        String discountChoice = scanner.nextLine();

        PricingStrategy strategy = switch (discountChoice) {
            case "2" -> new StudentPricing();
            case "3" -> new HappyHourPricing();
            default -> new RegularPricing();
        };

        PriceCalculator calculator = new PriceCalculator(strategy);

        System.out.println("Choose pizza type:");
        System.out.println("1. Single Pizza");
        System.out.println("2. Half & Half Combo");
        System.out.print("Choice: ");
        String typeChoice = scanner.nextLine();

        Pizza pizza;

        if ("2".equals(typeChoice)) {
            //creez half half
            factory.printMenu();
            System.out.print("First pizza: ");
            Pizza pizza1 = factory.create(scanner.nextLine());

            factory.printMenu();
            System.out.print("Second pizza: ");
            Pizza pizza2 = factory.create(scanner.nextLine());

            CompositePizza halfHalf = new CompositePizza();
            halfHalf.add(pizza1);
            halfHalf.add(pizza2);
            pizza = halfHalf;
        } else {
            //sau normala
            factory.printMenu();
            System.out.print("Choose pizza: ");
            pizza = factory.create(scanner.nextLine());
        }

        System.out.print("Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine());

        double total = calculator.calculateTotal(pizza, qty);

        System.out.printf("%s x%d = %.2f %s%n",
                pizza.getName(), qty, total, PizzaConfig.CURRENCY);
    }
}