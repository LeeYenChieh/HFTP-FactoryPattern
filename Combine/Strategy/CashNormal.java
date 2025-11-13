package Combine.Strategy;

public class CashNormal implements CashSuper {
    public CashNormal(){}

    public float getResult(float price, int num){
        return price * num;
    }
}
