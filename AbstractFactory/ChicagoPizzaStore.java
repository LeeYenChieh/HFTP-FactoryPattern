package AbstractFactory;

import AbstractFactory.IngredientFactory.ChicagoPizzaIngredientFactory;
import AbstractFactory.IngredientFactory.PizzaIngredientFactory;

public class ChicagoPizzaStore extends PizzaStore {
    public ChicagoPizzaStore(){}

    protected Pizza createPizza(String type){
        Pizza pizza = null;
        PizzaIngredientFactory inFactory = new ChicagoPizzaIngredientFactory();

        if(type.equals("cheese")){
            pizza = new ChicagoStyleCheesePizza(inFactory);
        }
        else if(type.equals("greek")){
            pizza = new ChicagoStyleGreekPizza(inFactory);
        }
        else if(type.equals("pepperoni")){
            pizza = new ChicagoStylePepperoniPizza(inFactory);
        }

        return pizza;
    }
}
