package Combine.Decorator;

public class CashContext {
    ISale cashSuper;

    public CashContext(){}

    public void setCashSuper(ISale c){
        this.cashSuper = c;
    }

    public float getResult(float price, int num){
        return this.cashSuper.getResult(price, num);
    }
}
