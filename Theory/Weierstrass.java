package theory;

import bignumber.BigNumber;
import java.util.ArrayList;
import java.util.HashMap;
import upgrade.Milestone;
import upgrade.Variable;

public class Weierstrass {

    //Values that all theories have
    public HashMap<String, Variable> variables = new HashMap<>();
    public HashMap<String, Milestone> milestones = new HashMap<>();

    public BigNumber rho = BigNumber.ZERO; public BigNumber rhodot = BigNumber.ZERO;
    public BigNumber rhodotdot = BigNumber.ZERO; public BigNumber rhodotdotdot = BigNumber.ZERO;

    public BigNumber tau = BigNumber.ZERO; public BigNumber taudot = BigNumber.ZERO;
    public BigNumber taudotdot = BigNumber.ZERO; public BigNumber taudotdotdot = BigNumber.ZERO;

    public BigNumber maxTau = BigNumber.ZERO;
    public BigNumber maxRho = BigNumber.ZERO;

    public BigNumber pubMulti = BigNumber.ZERO; public BigNumber totalPubMulti = BigNumber.ONE;
    public BigNumber pubMarkRho = BigNumber.ZERO; public BigNumber pubMarkTau = BigNumber.ZERO;

    public BigNumber elapsedTime = BigNumber.ZERO; 

    //Values specific to this theory (Weierstrass)
    public double[] milestoneUnlockRhos = new double[]
    {10, 25, 40, 55, 70, 100, 140, 200};
    public BigNumber q = BigNumber.ZERO; public BigNumber qdot = BigNumber.ZERO;
    public BigNumber qdotdot = BigNumber.ZERO; public BigNumber qdotdotdot = BigNumber.ZERO;
    public BigNumber chi = BigNumber.ZERO;
    public BigNumber sn = BigNumber.ZERO;

    //Misc values
    public static BigNumber AD_BONUS = new BigNumber(1.5);
    public static BigNumber TICK_LENGTH = new BigNumber(0.1);

    public Weierstrass() {
        initVariables();
        initMilestones();
        initPubMulti(new BigNumber("1"));
    }

    public Weierstrass(BigNumber rho) {
        initVariables();
        if(BigNumber.compareTo(rho, new BigNumber("1e200")) >= 0) {
            initMilestones();
            this.milestones.get("q1exp").currentLevel = 4;
            this.milestones.get("c2var").currentLevel = 1;
            this.milestones.get("chiUpgrade").currentLevel = 3;
        } else {
            initMilestones();
        }
        initPubMulti(rho);
    }


    /**Initialise a variable
     * 
     * costScaling1 is the first non zero cost.
     * costScaling2 is the cost scaling per level.
     */
    public void initVariables() {

        //Variable q1
        Variable q1 = new Variable();
        q1.name = "q1";
        q1.level = 0;
        q1.startingCost = BigNumber.ZERO;
        q1.costScaling1 = new BigNumber("10");
        q1.costScaling2 = new BigNumber(Math.pow(2, 3.38/4.0));
        q1.costCurrency = "rho";
        q1.nextCost = BigNumber.ZERO;

        q1.startingValue = BigNumber.ZERO;
        q1.valueScaling1 = new BigNumber("2");
        q1.valueScaling2 = new BigNumber("10");
        q1.valueScaling3 = BigNumber.ZERO;
        q1.scalingType = "piecewise";

        q1.cumulativeCost = BigNumber.ZERO;

        variables.put("q1", q1);

        q1.update();

        //Variable q2
        Variable q2 = new Variable();
        q2.name = "q2";
        q2.level = 0;
        q2.startingCost = new BigNumber("1000");
        q2.costScaling1 = new BigNumber("1000");
        q2.costScaling2 = new BigNumber(Math.pow(2, 3.38*3.0));
        q2.costCurrency = "rho";
        q2.nextCost = BigNumber.ZERO;

        q2.startingValue = BigNumber.ONE;
        q2.valueScaling1 = BigNumber.ONE;
        q2.valueScaling2 = new BigNumber("2");
        q2.valueScaling3 = BigNumber.ZERO;
        q2.scalingType = "exponential";

        q2.cumulativeCost = BigNumber.ZERO;

        variables.put("q2", q2);

        q2.update();

        //Variable n
        Variable n = new Variable();
        n.name = "n";
        n.level = 0;
        n.startingCost = new BigNumber("20");
        n.costScaling1 = new BigNumber("20");
        n.costScaling2 = new BigNumber(Math.pow(2, 3.38));
        n.costCurrency = "rho";
        n.nextCost = BigNumber.ZERO;

        n.startingValue = BigNumber.ZERO;
        n.valueScaling1 = BigNumber.ZERO;
        n.valueScaling2 = BigNumber.ONE;
        n.valueScaling3 = BigNumber.ZERO;
        n.scalingType = "linear";

        n.cumulativeCost = BigNumber.ZERO;

        variables.put("n", n);

        n.update();

        //Variable c1
        Variable c1 = new Variable();
        c1.name = "c1";
        c1.level = 0;
        c1.startingCost = new BigNumber("50");
        c1.costScaling1 = new BigNumber("50");
        c1.costScaling2 = new BigNumber(Math.pow(2, 3.38/1.5));
        c1.costCurrency = "rho";
        c1.nextCost = BigNumber.ZERO;

        c1.startingValue = BigNumber.ONE;
        c1.valueScaling1 = new BigNumber("2");
        c1.valueScaling2 = new BigNumber("50");
        c1.valueScaling3 = BigNumber.ONE;
        c1.scalingType = "piecewise";

        c1.cumulativeCost = BigNumber.ZERO;

        variables.put("c1", c1);

        c1.update();

        //Variable c2
        Variable c2 = new Variable();
        c2.name = "c2";
        c2.level = 0;
        c2.startingCost = new BigNumber("1e10");
        c2.costScaling1 = new BigNumber("1e10");
        c2.costScaling2 = new BigNumber(Math.pow(2, 3.38*10));
        c2.costCurrency = "rho";
        c2.nextCost = BigNumber.ZERO;

        c2.startingValue = BigNumber.ONE;
        c2.valueScaling1 = BigNumber.ONE;
        c2.valueScaling2 = new BigNumber("2");
        c2.valueScaling3 = BigNumber.ZERO;
        c2.scalingType = "exponential";

        c2.cumulativeCost = BigNumber.ZERO;

        c2.update();

        variables.put("c2", c2);


       
    }

    public void initMilestones() {
  
        Milestone q1exp = new Milestone();
        q1exp.name = "q1exp";
        q1exp.theoryName = "Weierstrass";
        q1exp.rhoRequirement = new ArrayList<>();
        q1exp.milestonePosition = 0;
        q1exp.maxLevel = 4;
        q1exp.currentLevel = 0;
        q1exp.description = "";

        Milestone c2Var = new Milestone();
        c2Var.name = "c2var";
        c2Var.theoryName = "Weierstrass";
        c2Var.rhoRequirement = new ArrayList<>();
        c2Var.milestonePosition = 1;
        c2Var.maxLevel = 1;
        c2Var.currentLevel = 0;
        c2Var.description = "";

        Milestone chiUpgrade = new Milestone();
        chiUpgrade.name = "chiUpgrade";
        chiUpgrade.theoryName = "Weierstrass";
        chiUpgrade.rhoRequirement = new ArrayList<>();
        chiUpgrade.milestonePosition = 2;
        chiUpgrade.maxLevel = 3;
        chiUpgrade.currentLevel = 0;
        chiUpgrade.description = "";

        milestones.put("q1exp", q1exp);
        milestones.put("c2var", c2Var);
        milestones.put("chiUpgrade", chiUpgrade);
    }
    
    public void initPubMulti(BigNumber rho) {

        this.totalPubMulti = BigNumber.power(rho, new BigNumber(0.375/2.5));
        this.pubMarkRho = rho;
        this.pubMarkTau = BigNumber.power(rho, new BigNumber(0.4));
        
        
        
    }
    
    public void runTick() {  
        BigNumber q1Term = BigNumber.power(
            this.variables.get("q1").currentValue, new BigNumber(1+this.milestones.get("q1exp").currentLevel * 0.01));
        this.rhodot = BigNumber.multiply(
                        q1Term, 
                        this.variables.get("q2").currentValue, 
                        this.q, 
                        this.totalPubMulti, 
                        Weierstrass.AD_BONUS);
        this.taudot = BigNumber.power(
            this.rhodot, new BigNumber(0.4));

        this.rho = BigNumber.add(this.rho, this.rhodot);
        this.q = BigNumber.add(this.q, this.qdot);
        this.elapsedTime = BigNumber.add(this.elapsedTime, new BigNumber("0.1"));
        if(BigNumber.compareTo(this.rho, this.maxRho) == 1) {
            this.maxRho = this.rho;
        }
        
    }

    public void buyUpgrade(String name) {
        this.calculateFixedLocalValues();
        if(BigNumber.compareTo(this.variables.get(name).nextCost, this.rho) <= 0) {
            this.rho = BigNumber.subtract(this.rho, this.variables.get(name).nextCost);
            this.variables.get(name).incrementLevel(1);  
        } else {
            return;
        } 
    }

    public void publish() {
         this.totalPubMulti = BigNumber.power(
            this.pubMarkTau, new BigNumber(0.375));
        this.initVariables();
    }

    /**Calculates fixed local values between each upgrade buys. */
    protected void calculateFixedLocalValues() {
        this.calculateChi();
        this.calculateSn();

        //qdot term
        this.qdot = BigNumber.divide(
            this.sn, new BigNumber(Math.sin(this.chi.getDoubleValue())));
        if(this.milestones.get("c2var").currentLevel == 1) {
            this.qdot = BigNumber.multiply(
                this.qdot, this.variables.get("c2").currentValue);
        }
        this.qdot = BigNumber.multiply(this.qdot, Weierstrass.AD_BONUS);
    }

    public void calculateChi() {
        //numerator of chi term
        BigNumber a = BigNumber.multiply(this.variables.get("c1").currentValue,  
                    this.variables.get("n").currentValue, BigNumber.PI);
        //denominator of chi term
        BigNumber b = BigNumber.add(this.variables.get("c1").currentValue, 
                        BigNumber.divide(this.variables.get("n").currentValue,
                            BigNumber.power(
                                BigNumber.THREE, new BigNumber(this.milestones.get("chiUpgrade").currentLevel))));
        BigNumber bn = BigNumber.divide(a, b);
        bn = BigNumber.add(bn, BigNumber.ONE);
        this.chi = bn;
    }

    public void calculateSn() {
        //sn term
        BigNumber bn = BigNumber.ONE;
        for(int k = 1; k < variables.get("n").level + 1; k++) {
            bn = BigNumber.multiply(bn, 
            BigNumber.subtract(BigNumber.ONE, 
                BigNumber.power(
                    BigNumber.divide(
                        this.chi, BigNumber.multiply(new BigNumber(k), BigNumber.PI))
                        , BigNumber.TWO)));

        }
        bn = BigNumber.multiply(this.chi, bn);
        this.sn = bn;
    }
}
