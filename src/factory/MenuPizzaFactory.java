package factory;
import model.*;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class MenuPizzaFactory implements PizzaFactory {
    private final Map<String, Supplier<Pizza>> pizzaRegistry = new HashMap<>();

    public MenuPizzaFactory() {
        register("1", Margherita::new);
        register("2", Pepperoni::new);
        register("3", Cheese::new);
        register("4", QuattroFromaggi::new);
    }
    private void register(String name, Supplier<Pizza> supplier) {
        pizzaRegistry.put(name, supplier);
    }

    @Override
    public Pizza create(String name) {
        Supplier<Pizza> supplier = pizzaRegistry.get(name);
       if(supplier != null) {
           return supplier.get();
       }
       throw new IllegalArgumentException("Pizza unknown" + name);
    }
    public void printMenu() {
        System.out.println("Menu");
        System.out.println("1. Margherita");
        System.out.println("2. Pepperoni");
        System.out.println("3. Cheese");
        System.out.println("4. Quattro Fromaggi");
    }
}
