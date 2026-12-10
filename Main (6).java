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
		
		long [] prefix = new long[n];
		prefix[0] = sales[0];
		for(int i = 1; i<n; i++){
		    prefix[i] = prefix[i-1] + sales[i];
		}
		System.out.println(Arrays.toString(prefix));
	}
}