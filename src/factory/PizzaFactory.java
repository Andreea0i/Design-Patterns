package factory;
import model.Pizza;

public interface PizzaFactory {
    Pizza create(String name);
    void printMenu();
}
