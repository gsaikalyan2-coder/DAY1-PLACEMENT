/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
	    int [] Array = {10,20,30,40,50,60};
	    int n = Array.length;
	    for(int i = 0; i<n; i++)
	    {
	        for(int j = i; j<n; j++)
	        {
	            for(int k = j; k<=j; k++)
	            {
	                System.out.print(Array[k] + " ");
	            }  
	        }
	            System.out.println();
	            
	        
	    }
	
	}
}
