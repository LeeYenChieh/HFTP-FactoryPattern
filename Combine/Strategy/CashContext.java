package Combine.Strategy;

public class CashContext {
    CashSuper cashSuper;

    public CashContext(){}

    public void setCashSuper(CashSuper c){
        this.cashSuper = c;
    }

    public float getResult(float price, int num){
        return this.cashSuper.getResult(price, num);
    }
}
