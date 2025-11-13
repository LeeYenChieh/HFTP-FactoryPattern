package Factory;

public class ChicagoPizzaStore extends PizzaStore {
    public ChicagoPizzaStore(){}

    protected Pizza createPizza(String type){
        Pizza pizza = null;

        if(type.equals("cheese")){
            pizza = new ChicagoStyleCheesePizza();
        }
        else if(type.equals("greek")){
            pizza = new ChicagoStyleGreekPizza();
        }
        else if(type.equals("pepperoni")){
            pizza = new ChicagoStylePepperoniPizza();
        }

        return pizza;
    }
}
