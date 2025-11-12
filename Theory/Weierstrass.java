package Theory;
import java.util.ArrayList;
import java.util.HashMap;

import BigNumber.LNS;
import Upgrade.Milestone;
import Upgrade.Variable;

public class Weierstrass {

    //Values that all theories have
    public HashMap<String, Variable> variables = new HashMap<>();
    public HashMap<String, Milestone> milestones = new HashMap<>();

    public double rho = 0; public double rhodot = 0;
    public double rhodotdot = 0; public double rhodotdotdot = 0;

    public double tau = 0; public double taudot = 0;
    public double taudotdot = 0; public double taudotdotdot = 0;

    public double maxTau = 0;

    public double pubMulti = 0; public double totalPubMulti = 0;
    public double pubMarkRho = 0; public double pubMarkTau = 0;

    public double elapsedTime = 0; 

    //Values specific to this theory (Weierstrass)
    public double[] milestoneUnlockRhos = new double[]
    {10, 25, 40, 55, 70, 100, 140, 200};
    public double q = 0; public double qdot = 0;
    public double qdotdot = 0; public double qdotdotdot = 0;
    public double chi = 0;
    public double sn = 0;

    //Misc values
    public static double AD_BONUS = Math.log10(1.5);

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
        q1.startingCost = Math.log10(0.000001);
        q1.costScaling1 = Math.log10(10);
        q1.costScaling2 = 3.38/4.0;
        q1.costCurrency = "rho";
        q1.nextCost = Math.log10(0.000001);

        q1.startingValue = Math.log10(0.000001);
        q1.valueScaling1 = (2);
        q1.valueScaling2 = (10);
        q1.valueScaling3 = (0);
        q1.scalingType = "piecewise";

        q1.cumulativeCost = Math.log10(0.000001);

        variables.put("q1", q1);

        q1.update();

        //Variable q2
        Variable q2 = new Variable();
        q2.name = "q2";
        q2.level = 0;
        q2.startingCost = Math.log10(1000);
        q2.costScaling1 = Math.log10(1000);
        q2.costScaling2 = 3.38*3.0;
        q2.costCurrency = "rho";
        q2.nextCost = Math.log10(0.000001);

        q2.startingValue = Math.log10(1);
        q2.valueScaling1 = (1);
        q2.valueScaling2 = (2);
        q2.valueScaling3 = (0);
        q2.scalingType = "exponential";

        q2.cumulativeCost = Math.log10(0.000001);

        variables.put("q2", q2);

        q2.update();

        //Variable n
        Variable n = new Variable();
        n.name = "n";
        n.level = 0;
        n.startingCost = Math.log10(20);
        n.costScaling1 = Math.log10(20);
        n.costScaling2 = 3.38;
        n.costCurrency = "rho";
        n.nextCost = Math.log10(0.000001);

        n.startingValue = Math.log10(0.00001);
        n.valueScaling1 = (0);
        n.valueScaling2 = (1);
        n.valueScaling3 = (0);
        n.scalingType = "linear";

        n.cumulativeCost = Math.log10(0.000001);

        variables.put("n", n);

        n.update();

        //Variable c1
        Variable c1 = new Variable();
        c1.name = "c1";
        c1.level = 0;
        c1.startingCost = Math.log10(50);
        c1.costScaling1 = Math.log10(50);
        c1.costScaling2 = 3.38/1.5;
        c1.costCurrency = "rho";
        c1.nextCost = Math.log10(0.000001);

        c1.startingValue = Math.log10(1);
        c1.valueScaling1 = (2);
        c1.valueScaling2 = (50);
        c1.valueScaling3 = (1);
        c1.scalingType = "piecewise";

        c1.cumulativeCost = Math.log10(0.000001);

        variables.put("c1", c1);

        c1.update();

        //Variable c2
        Variable c2 = new Variable();
        c2.name = "c2";
        c2.level = 0;
        c2.startingCost = Math.log10(Math.pow(10, 10));
        c2.costScaling1 = Math.log10(Math.pow(10, 10));
        c2.costScaling2 = 3.38*10;
        c2.costCurrency = "rho";
        c2.nextCost = Math.log10(0.000001);

        c2.startingValue = Math.log10(1);
        c2.valueScaling1 = (1);
        c2.valueScaling2 = (2);
        c2.valueScaling3 = (0);
        c2.scalingType = "exponential";

        c2.cumulativeCost = Math.log10(0.000001);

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
        double a = variables.get("c1").currentValue + 
                    variables.get("n").currentValue;
        //denominator of chi term
        double b = Math.log10(Math.pow(3, milestones.get("chiUpgrade").currentLevel));
        double c = variables.get("n").currentValue - b;
        double d = variables.get("c1").currentValue;
        d = LNS.add(d, c);
        d = a - d;
        d = d + Math.log10(Math.PI);
        d = LNS.add(d, Math.log10(1));
        this.chi = d;

        //sn term
        b = 0;
        for(int k = 1; k < variables.get("n").level + 1; k++) {
            a = 2 * (this.chi - Math.log10(k) - Math.log10(Math.PI));
            a = LNS.subtract(Math.log10(1), a);
            b += a;
        }
        b = b + this.chi;
        this.sn = b;

        //qdot term
        this.qdot = this.sn - Math.sin(Math.pow(10,chi));
        this.qdotdot = Math.log10(0.000001);
        this.qdotdotdot = Math.log10(0.0000001);
    }
}
