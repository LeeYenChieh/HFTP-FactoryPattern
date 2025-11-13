package Combine.Decorator;

public class CashSuper implements ISale {
    ISale component;

    public CashSuper(ISale c){
        this.component = c;
    }

    public float getResult(float price, int num){
        return this.component.getResult(price, num);
    }
}