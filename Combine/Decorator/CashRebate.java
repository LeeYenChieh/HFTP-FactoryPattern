package Combine.Decorator;

public class CashRebate extends CashSuper{
    public float rebate;

    public CashRebate(ISale component, float rebate){
        super(component);
        this.rebate = rebate;
    }

    public float getResult(float price, int num){
        float result = super.getResult(price, num);
        return result * this.rebate;
    }
}
