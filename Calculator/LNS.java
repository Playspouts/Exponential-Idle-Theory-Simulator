package Calculator;

/**
 * A class dealing with logarithmic number system (LNS) and their operations.
 * An LNS number of 2 = 10^2 in normal number.
 * Mainly supports add and subtract as these are non trivial.
 * To multiply 2 LNS numbers, simply add them, as log(a) + log(b) = log(ab)
 */
public class LNS {


    public static double add (double a, double b) {
       return Math.log10(1 + Math.pow(10, b-a)) + (a);
    }

    public static double add (double a, double b, double c) {
      return LNS.add(a, LNS.add(b, c));
    }

    public static double add (double a, double b, double c, double d) {
      return LNS.add(LNS.add(a, b), LNS.add(c, d));
    }


    public static double subtract (double a, double b) {
        return Math.log10(Math.abs(1 - Math.pow(10, b-a))) + (a);
     }

}
