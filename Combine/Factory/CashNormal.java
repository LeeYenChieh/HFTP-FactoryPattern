package Combine.Factory;

public class CashNormal implements ISale {
    public CashNormal(){}

    public float getResult(float price, int num){
        return price * num;
    }
}
