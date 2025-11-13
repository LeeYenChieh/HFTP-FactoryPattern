package Combine.Decorator;

public class Main {
    public static void main(String[] args) {
        CashContext cashContext = new CashContext();
        int type = 1;

        if(type == 1){
            cashContext.setCashSuper(new CashNormal());
        } 
        else if(type == 2){
            ISale c = new CashNormal();
            c = new CashRebate(c, 0.5f);
            cashContext.setCashSuper(c);
        }
        else if(type == 3){
            ISale c = new CashNormal();
            c = new CashRebate(c, 0.8f);
            cashContext.setCashSuper(c);
        }
        else if(type == 4){
            ISale c = new CashNormal();
            c = new CashReturn(c, 100, 50);
            cashContext.setCashSuper(c);
        }
        else if(type == 5){
            ISale c = new CashNormal();
            c = new CashRebate(c, 0.5f);
            c = new CashReturn(c, 100, 50);
            cashContext.setCashSuper(c);
        }

        float result = cashContext.getResult(200, 3);
        System.out.println(result);
    }
}
