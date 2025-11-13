package AbstractFactory;

import AbstractFactory.IngredientFactory.NYPizzaIngredientFactory;
import AbstractFactory.IngredientFactory.PizzaIngredientFactory;



public class NYPizzaStore extends PizzaStore {
    public NYPizzaStore(){}

    protected Pizza createPizza(String type){
        Pizza pizza = null;
        PizzaIngredientFactory inFactory = new NYPizzaIngredientFactory();

        if(type.equals("cheese")){
            pizza = new NYStyleCheesePizza(inFactory);
        }
        else if(type.equals("greek")){
            pizza = new NYStyleGreekPizza(inFactory);
        }
        else if(type.equals("pepperoni")){
            pizza = new NYStylePepperoniPizza(inFactory);
        }

        return pizza;
    }
}
