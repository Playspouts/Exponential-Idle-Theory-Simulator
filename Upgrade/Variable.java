package upgrade;

import bignumber.BigNumber;

public class Variable {

    public String name;
    public int level;
    public BigNumber startingCost;
    public BigNumber costScaling1;
    public BigNumber costScaling2;
    public String costCurrency;
    public BigNumber nextCost;

    public BigNumber startingValue;
    public BigNumber valueScaling1;
    public BigNumber valueScaling2;
    public BigNumber valueScaling3;
    public String scalingType;
    public BigNumber currentValue;

    public boolean isActive;

    public BigNumber cumulativeCost;


    /**Increments level and update variables.
     * 
     * @param number
     */
    public void incrementLevel(int number) {

        this.level = this.level + number;

        this.updateValueFromLevel();
        this.updateCostFromLevel();

    }

    public void update() {
        this.updateValueFromLevel();
        this.updateCostFromLevel();
    }

    public void updateValueFromLevel() {
        if(this.scalingType.equalsIgnoreCase("piecewise")) {
            BigNumber bn = BigNumber.add(
                BigNumber.remainder(new BigNumber(this.level), this.valueScaling2), 
                this.valueScaling2);
            BigNumber bn2 = BigNumber.floor(BigNumber.divide(new BigNumber(this.level), this.valueScaling2));
            bn2 = BigNumber.power(this.valueScaling1, bn2);
            bn = BigNumber.multiply(bn, bn2);
            bn = BigNumber.add(BigNumber.subtract(bn, this.valueScaling2), this.valueScaling3);
            
            this.currentValue = bn;

        } else if(this.scalingType.equalsIgnoreCase("exponential")) {
            this.currentValue = this.valueScaling2.pow(this.level, MathContext.DECIMAL32).multiply(this.valueScaling1, MathContext.DECIMAL32);
        } else if(this.scalingType.equalsIgnoreCase("linear")) {
            this.currentValue = this.valueScaling2.multiply(new BigNumber(this.level)).add(this.valueScaling1);
        }
    }

    public void updateCostFromLevel() {
        
        if(this.startingCost.compareTo(BigNumber.ZERO) == 0) {
            if(this.level == 0) {
                this.nextCost = BigNumber.ZERO;
            } else {
                this.nextCost = this.costScaling2.pow(this.level - 1, MathContext.DECIMAL32).multiply(this.costScaling1, MathContext.DECIMAL32);
            }
        } else {
            this.nextCost = this.costScaling2.pow(this.level, MathContext.DECIMAL32).multiply(this.costScaling1, MathContext.DECIMAL32);
        }
    }
}









