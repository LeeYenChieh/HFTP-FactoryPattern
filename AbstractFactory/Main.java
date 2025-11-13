package AbstractFactory;


public class Main {
    public static void main(String[] args) {
        PizzaStore NYStore = new NYPizzaStore();
        NYStore.orderPizza("cheese");
        NYStore.orderPizza("greek");
        NYStore.orderPizza("pepperoni");

        PizzaStore ChicagoStore = new ChicagoPizzaStore();
        ChicagoStore.orderPizza("cheese");
        ChicagoStore.orderPizza("greek");
        ChicagoStore.orderPizza("pepperoni");
    }
}
