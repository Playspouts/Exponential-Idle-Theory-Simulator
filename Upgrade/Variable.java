package Upgrade;
import BigNumber.LNS;

public class Variable {

    public String name;
    public int level;
    public double startingCost;
    public double costScaling1;
    public double costScaling2;
    public String costCurrency;
    public double nextCost;

    public double startingValue;
    public double valueScaling1;
    public double valueScaling2;
    public double valueScaling3;
    public String scalingType;
    public double currentValue;

    public boolean isActive;

    public double cumulativeCost;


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
        if(scalingType.equalsIgnoreCase("piecewise")) {
            double a = valueScaling2;
            double b = level % valueScaling2;

            double c = Math.log10(valueScaling1) * (Math.floor(level / valueScaling2));
            double d = -valueScaling2 + valueScaling3;
            double f= LNS.add(Math.log10(a), Math.log10(b)) + c;
            double g = LNS.subtract(f, Math.log10(Math.abs(d)));

            this.currentValue = g;

        } else if(scalingType.equalsIgnoreCase("exponential")) {
            double a = Math.log10(valueScaling2) * level;

            this.currentValue = a;
        } else if(scalingType.equalsIgnoreCase("linear")) {
            double a = Math.log10(valueScaling2*level + valueScaling1);

            this.currentValue = a;
        }
    }

    public void updateCostFromLevel() {
        if(startingCost < Math.log10(0.001)) {
            if(level == 0) {
                this.nextCost = Math.log10(0.000001);
            } else {
                this.nextCost = costScaling1 + (level - 1) *(costScaling2 * Math.log10(2));
            }
        } else {
            this.nextCost = costScaling1 + level *(costScaling2 * Math.log10(2));
        }
    }

   
    }









