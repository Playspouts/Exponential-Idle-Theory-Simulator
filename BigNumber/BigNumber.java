package bignumber;

/**A class to represent numbers that are too big to be defined as a double. */
public class BigNumber {

    public double LNS; // LNS form
    public double mantissa; //LHS of scientific number
    public double exponent; //RHS of scientific number
    public boolean isPositive = true;

    public BigNumber(String number) {

        //split into mantissa and exponent
        String[] split = number.split("e");
        this.mantissa = Double.parseDouble(split[0]);
        this.exponent = Double.parseDouble(split[1]);

        if(mantissa == 0) {
            this.LNS = Double.MIN_VALUE;
            return;
        }
        if(this.mantissa < 0) {
            isPositive = false;
            this.mantissa = Math.abs(this.mantissa);
        }

        this.LNS = Math.log10(this.mantissa) + this.exponent;
        this.exponent = Math.floor(this.LNS);
        this.mantissa = Math.pow(10, this.LNS - this.exponent);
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

    public BigNumber add(double number) {
        if(number == 0) {
            return this;
        } else if(number < 0) {
            return this.subtract(number);
        } else {
            if(this.isPositive == true) {
                double a = Math.log10(number);
                double b = Math.log10(1 + Math.pow(10, this.LNS-a)) + (a);
                return new BigNumber(b);
            } else {
                double a = Math.log10(number);
                if(a > this.LNS) {
                    double b = Math.log10(1 - Math.pow(10, this.LNS - a)) + a;
                    return new BigNumber(b);
                }
            }
            
        }
        return null;
        
    }

    public BigNumber subtract(double number) {
        return new BigNumber(2);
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
