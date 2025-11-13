package upgrade;
import java.math.BigDecimal;
import java.math.RoundingMode;

import bignumber.LNS;

public class Variable {

    public String name;
    public int level;
    public BigDecimal startingCost;
    public BigDecimal costScaling1;
    public BigDecimal costScaling2;
    public String costCurrency;
    public BigDecimal nextCost;

    public BigDecimal startingValue;
    public BigDecimal valueScaling1;
    public BigDecimal valueScaling2;
    public BigDecimal valueScaling3;
    public String scalingType;
    public BigDecimal currentValue;

    public boolean isActive;

    public BigDecimal cumulativeCost;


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
            BigDecimal bd = new BigDecimal(this.level).remainder(this.valueScaling2).add(new BigDecimal(10));
            int b = new BigDecimal(this.level).divide(this.valueScaling2).setScale(0, RoundingMode.DOWN).intValue();
            bd = this.valueScaling1.pow(b).multiply(bd);
            bd = bd.subtract(this.valueScaling2).add(this.valueScaling3);
            this.currentValue = bd;

        } else if(this.scalingType.equalsIgnoreCase("exponential")) {
            this.currentValue = this.valueScaling2.pow(this.level).multiply(this.valueScaling1);
        } else if(this.scalingType.equalsIgnoreCase("linear")) {
            this.currentValue = this.valueScaling2.multiply(new BigDecimal(this.level)).add(this.valueScaling1);
        }
    }

    public void updateCostFromLevel() {
        if(this.startingCost.compareTo(BigDecimal.ZERO) == 0) {
            if(this.level == 0) {
                this.nextCost = BigDecimal.ZERO;
            } else {
                this.nextCost = this.costScaling2.pow(this.level - 1).multiply(this.costScaling1);
            }
        } else {
            this.nextCost = this.costScaling2.pow(this.level).multiply(this.costScaling1);
        }
    }
}









