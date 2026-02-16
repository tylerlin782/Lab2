
/**
 * Program to show precision
 *
 * @author Tyler Lin
 * @version v1.0
 * @Since 2/15/2026
 */
public class Imprecision {
    public static void main (String[] args){
        double x = 12345.6789e200;
        double y,z, taxOnSale;
        y=1/x;
        z=x*y;
        
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z (x*y) is: " + z);
        System.out.println("The value of 1 - z is: " + (1-z));

    }//End of code

}

