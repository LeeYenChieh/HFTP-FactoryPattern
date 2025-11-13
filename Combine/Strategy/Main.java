package Combine.Strategy;

public class Main {
    public static void main(String[] args) {
        CashContext cashContext = new CashContext();
        int type = 1;

        if(type == 1){
            cashContext.setCashSuper(new CashNormal());
        } 
        else if(type == 2){
            cashContext.setCashSuper(new CashRebate(0.5f));
        }
        else if(type == 3){
            cashContext.setCashSuper(new CashRebate(0.8f));
        }
        else if(type == 4){
            cashContext.setCashSuper(new CashReturn(100, 50));
        }
        else if(type == 5){
            cashContext.setCashSuper(new CashReturn(550, 200));
        }

        float result = cashContext.getResult(200, 3);
        System.out.println(result);
    }
}
