package Lessons.PrintFMethod;
//print f method use 2 or 3 functions
//%d is a place holder for integer numbers only


public class PrintFMethod {
    public static void main(String[]args){
        System.out.printf("Print number: %d\n", 25);       // width determined by how many numbers are there
        System.out.printf("Print number: %2d\n", 255);     // %2d gives width of 2, number will override width
        System.out.printf("Print number: %6d\n", 25);      // %6d gives 6 width, 4 spaces with show in output
        System.out.printf("Print number: %6d\n", 2555555); //again number overrides column

        double amount = 12618.98;
        double interestRate =0.0013;
        double interest = amount * interestRate;
        System.out.printf("interest is $%4.2f\n", interest);  //% is place holder, 4 is # of column, .2 means 2 will be decimals,f means decimal number
        System.out.printf("interest is $%14.2f\n\n", interest); //place holder will be right justified, not left justified, width will be specified by value of variable (interest)
    }
}
