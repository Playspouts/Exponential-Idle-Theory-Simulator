import bignumber.BigNumber;
import theory.Weierstrass;


public class Main {

    public static void main(String[] args){

        Weierstrass ws = new Weierstrass(new BigNumber("1e300"));
        
        long a = System.nanoTime();
        for(int i = 0; i < 100; i++) {
            for(int j = 0; j < 40; j++) {
                ws.buyUpgrade("q1");
            ws.buyUpgrade("q2");
            ws.buyUpgrade("n");
            ws.buyUpgrade("c1");
            ws.buyUpgrade("c2");
            }
            

            ws.runTick();

            
            System.out.println(ws.maxRho + "\t" + ws.elapsedTime);
            //System.out.println(ws.chi);
            //System.out.println(ws.variables.get("c2").currentValue);
            //System.out.println(ws.variables.get("n").level);
            //System.out.println(ws.variables.get("q2").currentValue);
            
        }
        System.out.println((System.nanoTime() - a) / 10000);
        
    }
    
}
