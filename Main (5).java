/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Arrays;

public class Main
{
	public static void main(String[] args) {
		int [] sales = {1,2,3,4,5};
		int n = sales.length;
		
		long [] suffix = new long[n];
		suffix[n-1] = sales[n-1];
		for(int i = n-2; i>=0; i--){
		    suffix[i] = suffix[i+1] + sales[i];
		}
		System.out.println(Arrays.toString(suffix));
	}
}