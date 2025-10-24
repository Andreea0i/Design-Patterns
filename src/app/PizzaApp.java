package app;

import model.Pizza;
import service.PriceCalculator;
import util.PizzaConfig;
import factory.MenuPizzaFactory;
import factory.PizzaFactory;

import java.util.Scanner;

public class PizzaApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PriceCalculator calculator = new PriceCalculator();
        MenuPizzaFactory factory = new MenuPizzaFactory();

        factory.printMenu();
        System.out.print("Choose number: ");
        String choice = scanner.nextLine();

        try {
            Pizza pizza = factory.create(choice);
            System.out.print("Quantity: ");
            int qty = Integer.parseInt(scanner.nextLine());

            double total = calculator.calculateTotal(pizza, qty);
            System.out.printf("%s x%d = %.2f %s%n",
                    pizza.getName(), qty, total,PizzaConfig.CURRENCY);

        } catch (Exception e) {
            System.out.println("Invalid choice!");
        }
    }
}
