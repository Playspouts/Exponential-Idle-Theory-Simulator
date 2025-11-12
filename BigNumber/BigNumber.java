package BigNumber;

/**A class to represent numbers that are too big to be defined as a double. */
public class BigNumber {

    public double LNS; // LNS form
    public double mantissa; //LHS of scientific number
    public double exponent;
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


    public void display() {
        if(isPositive == false) {
            System.out.println("-" + this.mantissa + "e" + this.exponent);
        } else {
            System.out.println(this.mantissa + "e" + this.exponent);
        }
        

    }


    
}
