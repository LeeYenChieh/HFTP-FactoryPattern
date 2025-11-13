package Combine.Factory;

public class CashRebateReturnFactory implements IFactory {
    float rebate;
    float condition;
    float returnMoney;
    public CashRebateReturnFactory(float rebate, float condition, float returnMoney){
        this.rebate = rebate;
        this.condition = condition;
        this.returnMoney = returnMoney;
    }

    public ISale createSaleModel(){
        ISale c = new CashNormal();
        c = new CashRebate(c, this.rebate);
        c = new CashReturn(c, this.condition, this.returnMoney);

        return c;
    }
}
