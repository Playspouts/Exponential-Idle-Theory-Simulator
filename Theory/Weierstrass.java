package theory;
import bignumber.LNS;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import upgrade.Milestone;
import upgrade.Variable;

public class Weierstrass {

    //Values that all theories have
    public HashMap<String, Variable> variables = new HashMap<>();
    public HashMap<String, Milestone> milestones = new HashMap<>();

    public BigDecimal rho = BigDecimal.ZERO; public BigDecimal rhodot = BigDecimal.ZERO;
    public BigDecimal rhodotdot = BigDecimal.ZERO; public BigDecimal rhodotdotdot = BigDecimal.ZERO;

    public BigDecimal tau = BigDecimal.ZERO; public BigDecimal taudot = BigDecimal.ZERO;
    public BigDecimal taudotdot = BigDecimal.ZERO; public BigDecimal taudotdotdot = BigDecimal.ZERO;

    public BigDecimal maxTau = BigDecimal.ZERO;

    public BigDecimal pubMulti = BigDecimal.ZERO; public BigDecimal totalPubMulti = BigDecimal.ONE;
    public BigDecimal pubMarkRho = BigDecimal.ZERO; public BigDecimal pubMarkTau = BigDecimal.ZERO;

    public BigDecimal elapsedTime = BigDecimal.ZERO; 

    //Values specific to this theory (Weierstrass)
    public double[] milestoneUnlockRhos = new double[]
    {10, 25, 40, 55, 70, 100, 140, 200};
    public BigDecimal q = BigDecimal.ZERO; public BigDecimal qdot = BigDecimal.ZERO;
    public BigDecimal qdotdot = BigDecimal.ZERO; public BigDecimal qdotdotdot = BigDecimal.ZERO;
    public BigDecimal chi = BigDecimal.ZERO;
    public BigDecimal sn = BigDecimal.ZERO;

    //Misc values
    public static BigDecimal AD_BONUS = new BigDecimal(1.5);

    public Weierstrass() {
        initVariables();
        initMilestones();
        initPubMulti();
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
        q1.startingCost = BigDecimal.ZERO;
        q1.costScaling1 = new BigDecimal(Math.pow(2, 3.38/4.0));
        q1.costScaling2 = new BigDecimal(10);
        q1.costCurrency = "rho";
        q1.nextCost = BigDecimal.ZERO;

        q1.startingValue = BigDecimal.ZERO;
        q1.valueScaling1 = new BigDecimal(2);
        q1.valueScaling2 = new BigDecimal(10);
        q1.valueScaling3 = BigDecimal.ZERO;
        q1.scalingType = "piecewise";

        q1.cumulativeCost = BigDecimal.ZERO;

        variables.put("q1", q1);

        q1.update();

        //Variable q2
        Variable q2 = new Variable();
        q2.name = "q2";
        q2.level = 0;
        q2.startingCost = new BigDecimal(1000);
        q2.costScaling1 = new BigDecimal(1000);
        q2.costScaling2 = new BigDecimal(Math.pow(2, 3.38*3.0));
        q2.costCurrency = "rho";
        q2.nextCost = BigDecimal.ZERO;

        q2.startingValue = BigDecimal.ONE;
        q2.valueScaling1 = BigDecimal.ONE;
        q2.valueScaling2 = new BigDecimal(2);
        q2.valueScaling3 = BigDecimal.ZERO;
        q2.scalingType = "exponential";

        q2.cumulativeCost = BigDecimal.ZERO;

        variables.put("q2", q2);

        q2.update();

        //Variable n
        Variable n = new Variable();
        n.name = "n";
        n.level = 0;
        n.startingCost = new BigDecimal(20);
        n.costScaling1 = new BigDecimal(20);
        n.costScaling2 = new BigDecimal(Math.pow(2, 3.38));
        n.costCurrency = "rho";
        n.nextCost = BigDecimal.ZERO;

        n.startingValue = BigDecimal.ZERO;
        n.valueScaling1 = BigDecimal.ZERO;
        n.valueScaling2 = BigDecimal.ONE;
        n.valueScaling3 = BigDecimal.ZERO;
        n.scalingType = "linear";

        n.cumulativeCost = BigDecimal.ZERO;

        variables.put("n", n);

        n.update();

        //Variable c1
        Variable c1 = new Variable();
        c1.name = "c1";
        c1.level = 0;
        c1.startingCost = new BigDecimal(50);
        c1.costScaling1 = new BigDecimal(50);
        c1.costScaling2 = new BigDecimal(Math.pow(2, 3.38/1.5));
        c1.costCurrency = "rho";
        c1.nextCost = BigDecimal.ZERO;

        c1.startingValue = BigDecimal.ONE;
        c1.valueScaling1 = new BigDecimal(2);
        c1.valueScaling2 = new BigDecimal(50);
        c1.valueScaling3 = BigDecimal.ONE;
        c1.scalingType = "piecewise";

        c1.cumulativeCost = BigDecimal.ZERO;

        variables.put("c1", c1);

        c1.update();

        //Variable c2
        Variable c2 = new Variable();
        c2.name = "c2";
        c2.level = 0;
        c2.startingCost = new BigDecimal(Math.pow(10, 10));
        c2.costScaling1 = new BigDecimal(Math.pow(10, 10));
        c2.costScaling2 = new BigDecimal(Math.pow(2, 3.38*10));
        c2.costCurrency = "rho";
        c2.nextCost = BigDecimal.ZERO;

        c2.startingValue = BigDecimal.ONE;
        c2.valueScaling1 = BigDecimal.ONE;
        c2.valueScaling2 = new BigDecimal(2);
        c2.valueScaling3 = BigDecimal.ZERO;
        c2.scalingType = "exponential";

        c2.cumulativeCost = BigDecimal.ZERO;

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
    
    public void initPubMulti() {
        this.totalPubMulti = this.pubMarkTau * 0.375;
    }
    public void runTick() {

        this.rhodot = this.variables.get("q1").currentValue + 
                        this.variables.get("q2").currentValue + 
                        this.q + this.totalPubMulti + 
                        Weierstrass.AD_BONUS;
        this.taudot = this.rhodot * 0.4;

    }

    public void buyUpgrade(String name) {
        this.variables.get(name).incrementLevel(1);
    }

    public void publish() {
        this.totalPubMulti = this.maxTau * 0.375;
        this.initVariables();
    }

    /**Calculates fixed local values between each upgrade buys. */
    protected void calculateFixedLocalValues() {
        //numerator of chi term
        BigDecimal a = this.variables.get("c1").currentValue.multiply( 
                    this.variables.get("n").currentValue);
        //denominator of chi term
        BigDecimal b = this.variables.get("n").currentValue.divide(
            new BigDecimal(3).pow(this.milestones.get("chiUpgrade").currentLevel)).add(
                this.variables.get("c1").currentValue);
       
        this.chi = a.divide(b).multiply(new BigDecimal(Math.PI)).add(BigDecimal.ONE);
      
        //sn term
        a = BigDecimal.ONE;
        for(int k = 1; k < variables.get("n").level + 1; k++) {
            a = a.multiply(this.chi.divide(new BigDecimal(k*Math.PI)).pow(2).multiply(
                new BigDecimal(-1)).add(BigDecimal.ONE));
        }
        a = a.multiply(this.chi);
        this.sn = a;

        //qdot term
        this.qdot = this.sn.divide(new BigDecimal(Math.sin(this.chi.doubleValue())));
    }
}
