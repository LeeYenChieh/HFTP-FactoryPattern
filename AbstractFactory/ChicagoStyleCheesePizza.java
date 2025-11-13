package AbstractFactory;

import AbstractFactory.IngredientFactory.Cheese;
import AbstractFactory.IngredientFactory.Dough;
import AbstractFactory.IngredientFactory.PizzaIngredientFactory;
import AbstractFactory.IngredientFactory.Sauce;


public class ChicagoStyleCheesePizza extends Pizza {

    PizzaIngredientFactory inFactory;
    Dough dough;
    Sauce sauce;
    Cheese cheese;
    
    public ChicagoStyleCheesePizza(PizzaIngredientFactory inFactory){
        this.inFactory = inFactory;
    }

    public void prepare(){
        this.dough = this.inFactory.createDough();
        this.sauce = this.inFactory.createSauce();
        this.cheese = this.inFactory.createCheese();
        System.out.println("Prepare ChicagoStyle Cheese Pizza");
    }
}
