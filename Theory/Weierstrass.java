import java.util.ArrayList;
import java.util.HashMap;

public class Weierstrass {

    public ArrayList<Variable> variabless = new ArrayList<>();
    public HashMap<String, Variable> variables = new HashMap<>();
    public int[] milestones = new int[3];

    public Weierstrass() {
        initVariables();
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


    public void runTick() {

        double chi = Math.log10(Math.PI) + variables.get("c1").currentValue;

    }
}
