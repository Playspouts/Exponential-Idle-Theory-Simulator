public class Main {

    public static void main(String[] args){

        Weierstrass ws = new Weierstrass();

    for(int i = 0; i < 30; i++) {
        System.out.print(ws.variables.get(0).level + "\t");
        System.out.print(Math.round(Math.pow(10, ws.variables.get(0).currentValue)));
        System.out.print("\t");
        System.out.println(Math.round(Math.pow(10, ws.variables.get(0).nextCost)));

        ws.variables.get(0).incrementLevel(1);
    }

        
        
    }
    
}
