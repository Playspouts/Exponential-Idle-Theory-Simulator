package bignumber;

/**A class to represent numbers that are too big to be defined as a double. */
public class BigNumber {

    public double LNS; // LNS form
    public double mantissa; //LHS of scientific number
    public double exponent; //RHS of scientific number
    public boolean isPositive = true;

    public static BigNumber ZERO = new BigNumber(0);
    public static BigNumber ONE = new BigNumber(1);
    public static BigNumber TWO = new BigNumber(2);
    public static BigNumber THREE = new BigNumber(3);
    public static BigNumber TEN = new BigNumber(10);

    public static BigNumber PI = new BigNumber(Math.PI);

    public BigNumber(String number) {
        
        //split into mantissa and exponent
        String[] split = number.split("e");
        this.mantissa = Double.parseDouble(split[0]);
        this.exponent = Double.parseDouble(split[1]);

        if(this.mantissa == 0) {
            this.LNS = Double.MIN_VALUE;
            return;
        }
        if(this.mantissa < 0) {
            isPositive = false;
            this.mantissa = Math.abs(this.mantissa);
        }

        this.LNS = Math.log10(this.mantissa) + this.exponent;
        BigNumber.initFromLNS(LNS, isPositive);
    }

    public BigNumber(double number) {

        if(number < 0) {
            isPositive = false;
            number = number * -1;
        }
        if(number == 0) {
            this.LNS = Double.MIN_VALUE;
            this.mantissa = 0;
            this.exponent = Double.MIN_VALUE;
            return;
        }
        this.LNS = Math.log10(number);
        this.exponent = Math.floor(this.LNS);
        this.mantissa = Math.pow(10, this.LNS - this.exponent);


    }

    protected static BigNumber initFromLNS(double number, boolean isPositive) {
        BigNumber bn = new BigNumber(2);
        bn.LNS = number;
        bn.exponent = Math.floor(bn.LNS);
        bn.mantissa = Math.pow(10, bn.LNS - bn.exponent);
        bn.isPositive = isPositive;

        return bn;

    }


    public static BigNumber add(BigNumber number1, BigNumber number2) {
        //same sign, so positive + positive or negative add to negative number
        if(number1.isPositive == number2.isPositive) {
            double LNS = Math.log10(1 + Math.pow(10, number2.LNS - number1.LNS)) + number1.LNS;
            BigNumber bd = BigNumber.initFromLNS(LNS, number1.isPositive);
            return bd;
        } else { //different sign
            
            double d = Math.log10
            (Math.abs(1 - Math.pow(10, number1.LNS - number2.LNS))) + number2.LNS;
            if(number1.LNS > number2.LNS) {
                BigNumber bn = BigNumber.initFromLNS(d, number1.isPositive);
                return bn;
            } else {
                BigNumber bn = BigNumber.initFromLNS(d, number2.isPositive);
                return bn;
            }
            
            
        }
    }

    public static BigNumber add(BigNumber number1, BigNumber number2, BigNumber number3) {
        return BigNumber.add(BigNumber.add(number1, number2), number3);
    }

    public static BigNumber add(BigNumber number1, BigNumber number2, BigNumber number3, BigNumber number4) {
        return BigNumber.add(BigNumber.add(BigNumber.add(number1, number2), number3), number4);
    }

    public static BigNumber add(BigNumber number1, BigNumber number2, BigNumber number3, BigNumber number4, BigNumber number5) {
        return BigNumber.add(BigNumber.add(BigNumber.add(BigNumber.add(number1, number2), number3), number4), number5);
    }

    public static BigNumber subtract(BigNumber number1, BigNumber number2) {
        number2.isPositive = !number2.isPositive;
        return BigNumber.add(number1, number2);
        
    }
    
    public static BigNumber multiply(BigNumber number1, BigNumber number2) {
        if(number1.isPositive == number2.isPositive) {
            return BigNumber.initFromLNS(number1.LNS + number2.LNS, true);
        } else {
            return BigNumber.initFromLNS(number1.LNS + number2.LNS, false);
        }
    }

    public static BigNumber multiply(BigNumber number1, BigNumber number2, BigNumber number3) {
        BigNumber bn = BigNumber.multiply(number1, number2);
        return BigNumber.multiply(bn, number3);
    }

    public static BigNumber multiply(BigNumber number1, BigNumber number2, BigNumber number3, BigNumber number4) {
        BigNumber bn = BigNumber.multiply(number1, number2);
        BigNumber bn2 = BigNumber.multiply(number3, number4);
        return BigNumber.multiply(bn, bn2);
    }

    public static BigNumber multiply(BigNumber number1, BigNumber number2, BigNumber number3, BigNumber number4, BigNumber number5) {
        BigNumber bn = BigNumber.multiply(number1, number2, number3);
        BigNumber bn2 = BigNumber.multiply(number4, number5);
        return BigNumber.multiply(bn, bn2);
    }

    public static BigNumber divide(BigNumber number1, BigNumber number2) {
        
        number2.LNS = number2.LNS * - 1;
        return BigNumber.multiply(number1, number2);
    }
    
    public static BigNumber power(BigNumber number1, BigNumber power) {
        if(number1.isPositive == true) {
            return BigNumber.initFromLNS(number1.LNS * power.LNS, true);
        } else {
            return new BigNumber(0);
        }
    }
    
    public static BigNumber log10(BigNumber number1) {
        if(number1.isPositive == true) {
            if(number1.LNS < 1) {
                number1.isPositive = false;
            } else {
                number1.isPositive = true;
            }
            return BigNumber.initFromLNS(Math.log10(Math.abs(number1.LNS)), number1.isPositive);
        }
        return new BigNumber(0);
    }

    public static BigNumber floor(BigNumber number1) {
        double d = Math.floor(number1.getDoubleValue());
        BigNumber bn = new BigNumber(d);
        return bn;
        
    }

    public static int compareTo(BigNumber number1, BigNumber number2) {
        if(number1.LNS == number2.LNS && number1.isPositive == number2.isPositive) {
            return 0;
        } else if(number1.mantissa == 0 && number2.mantissa == 0) {
            return 0;
        } else if(number1.isPositive && !number2.isPositive) {
            return 1;
        } else if(!number1.isPositive && number2.isPositive) {
            return -1;
        } else if(number1.LNS > number2.LNS && number1.isPositive) {
            return 1;
        } else if(number1.LNS > number2.LNS && !number1.isPositive) {
            return -1;
        } else {
            return 0;
        }
    }

    public static BigNumber remainder(BigNumber number1, BigNumber number2) {
        BigNumber bn = BigNumber.divide(number1, number2);
        if(bn.LNS <= 0) {
            return number1;
        } else {    
            double value = Math.pow(10, bn.exponent) * bn.mantissa;
            value = Math.floor(value);
            bn = BigNumber.multiply(number2, new BigNumber(value));
            bn = BigNumber.subtract(number1, bn);
            return bn;
        }
    }
    
    public double getDoubleValue() {
        if(isPositive == true) {
            return this.mantissa * Math.pow(10, this.exponent);
        } else {
            return -1 * this.mantissa * Math.pow(10, this.exponent);
        }
    } 
    
    public void display() {
        if(isPositive == false) {
            System.out.println("-" + this.mantissa + "e" + this.exponent);
        } else {
            System.out.println(this.mantissa + "e" + this.exponent);
        }
    }
    
    public void display(String format) {
        if(format.equalsIgnoreCase("LNS")) {
            if(isPositive == false) {
                System.out.println("N " + this.LNS);
            } else {
                System.out.println(this.LNS);
            }
        }
    }


    
}
