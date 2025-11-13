
package AbstractFactory;

public abstract class Pizza {

    public Pizza(){}

    public void prepare(){
        System.out.println("Prepare Pizze");
    }

    public void bake(){
        System.out.println("Bake Pizze");
    }

    public void cut(){
        System.out.println("Cut Pizze");
    }

    public void box(){
        System.out.println("Box Pizze");
    }
}