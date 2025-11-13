package Combine.Factory;

public class CashReturnRebateFactory implements IFactory {
    float rebate;
    float condition;
    float returnMoney;
    public CashReturnRebateFactory(float rebate, float condition, float returnMoney){
        this.rebate = rebate;
        this.condition = condition;
        this.returnMoney = returnMoney;
    }

    public ISale createSaleModel(){
        ISale c = new CashNormal();
        c = new CashReturn(c, this.condition, this.returnMoney);
        c = new CashRebate(c, this.rebate);

        return c;
    }
}
