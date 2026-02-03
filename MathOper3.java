class MathOper3 {

public MathOper3 () {
n1 = 100;
n2 = 200;
// initialized objects, builder of the class
//default constructor
}

public MathOper3 (int x, int y) {
n1 = x;
n2 = y;
//called when objec has same parameters
}



// class blueprint
int n1 =0;
int n2 =0;

int getSum()  {return n1 + n2;}
int getDiff() {return n1 - n2;}
int getProd() {return n1 * n2;}
int getQuot() {return n1 / n2;}
int getRem()  {return n1 % n2;}
 
void displaySummary() {
System.out.println("Sum: " + getSum());
System.out.println("Difference: " + getDiff());
System.out.println("Product: " + getProd());
System.out.println("Quotient: " + getQuot());
System.out.println("Remainder: " + getRem());
}

}

