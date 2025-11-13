package Combine.Strategy;

public class CashRebate implements CashSuper{
    public float rebate;

    public CashRebate(float rebate){
        this.rebate = rebate;
    }

    public float getResult(float price, int num){
        return price * num * this.rebate;
    }
}
