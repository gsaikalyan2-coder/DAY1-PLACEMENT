/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main{
    public static class CalculatorMethods{
        public static double Addition(double a, double b){
            return a+b;
        }
        public static double Subtraction(double a, double b){
            return a-b;
        }    
        public static double Multiplication(double a, double b){
            return a*b;
        }
        public static double Division(double a, double b){
            if(b==0){
                System.out.println("Division by zero error");
                return Double.NaN;
            }
            else{
                return a/b;
            }
            
        }
    }        
    public static void main(String args[]){
    int a=5;
    int b=10;
    System.out.println("Addition:" + CalculatorMethods.Addition(a,b));
    System.out.println("Subtraction:" + CalculatorMethods.Subtraction(a,b));
    System.out.println("Multiplication:" + CalculatorMethods.Multiplication(a,b));
    System.out.println("Division:" + CalculatorMethods.Division(a,b));
    
    
    }
}

	
	

