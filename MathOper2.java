import java.util.*;
import java.text.DecimalFormat;
class MathOper2 {

static Scanner input = new Scanner(System.in);

static int getSum(int n1, int n2) {return n1 + n2;}

static int getDiff(int n1, int n2) {
return n1 - n2;
}

static int getProd(int n1, int n2) {
return n1 * n2;
}

static int getQuot(int n1, int n2) {
return n1 / n2;
}

static int getRem(int n1, int n2) {
return n1 & n2;
}

public static void main(String Kean[]) {
int n1, n2;

System.out.print("Enter First Number  :");
n1 = input.nextInt();
System.out.print("Enter Second Number :");
n2 = input.nextInt();

System.out.println("Sum        = " + getSum(n1, n2));
System.out.println("Difference = " + getDiff(n1, n2));
System.out.println("Product    = " + getProd(n1, n2));
System.out.println("Quotient   = " + getQuot(n1, n2));
System.out.println("Remainder  = " + getRem(n1, n2));


}
}
