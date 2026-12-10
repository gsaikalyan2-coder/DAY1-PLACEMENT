/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int [] array = {1,2,3,4};
		int sum = 0;
		for(int i = 1;i<array.length-1;i++){
		    sum = sum + array[i];
		    
		}
		System.out.print(sum);
		
	}
}
