package Combine.Strategy;

public class CashReturn implements CashSuper{
    public float condition;
    public float returnMoney;

    public CashReturn(float condition, float returnMoney){
        this.condition = condition;
        this.returnMoney = returnMoney;
    }

    public float getResult(float price, int num){
        if(price * num > this.condition)
            return price * num - this.returnMoney;
        return price * num;
    }
}
