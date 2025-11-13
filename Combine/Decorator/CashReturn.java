package Combine.Decorator;

public class CashReturn extends CashSuper{
    public float condition;
    public float returnMoney;

    public CashReturn(ISale c, float condition, float returnMoney){
        super(c);
        this.condition = condition;
        this.returnMoney = returnMoney;
    }

    public float getResult(float price, int num){
        float result = super.getResult(price, num);
        if(result > this.condition)
            return result - this.returnMoney;
        return result;
    }
}
