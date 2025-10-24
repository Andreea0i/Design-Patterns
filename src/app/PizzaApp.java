package app;

import factory.*;
import model.Pizza;
import service.PriceCalculator;
import Strategy.*;
import util.PizzaConfig;

import java.util.Scanner;

public class PizzaApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PizzaFactory factory = new MenuPizzaFactory();

        System.out.println("Choose your deal:");
        System.out.println("1. Regular");
        System.out.println("2. Student (-10%)");
        System.out.println("3. Happy Hour (-20%)");
        System.out.print("Choice: ");
        String discountChoice = sc.nextLine();

        PricingStrategy strategy = switch (discountChoice) {
            case "2" -> new StudentPricing();
            case "3" -> new HappyHourPricing();
            default -> new RegularPricing();
        };

        PriceCalculator calculator = new PriceCalculator(strategy);

        factory.printMenu();
        System.out.print("Choose number: ");
        String choice = sc.nextLine();

        try {
            Pizza pizza = factory.create(choice);
            System.out.print("Quantity: ");
            int qty = Integer.parseInt(sc.nextLine());

            double total = calculator.calculateTotal(pizza, qty);

            System.out.printf("%s x%d = %.2f %s%n",
                    pizza.getName(), qty, total, PizzaConfig.CURRENCY);

        } catch (Exception e) {
            System.out.println("Invalid choice!");
        }
    }
}
