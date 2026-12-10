
public class Main
{
	public static void main(String[] args) {
	    int [] arr = {1,2,3,4,5};
	    long maxSum = 0;
	    int n = arr.length;
	    for(int i = 0;i<n;i++){
	        long sum = 0;
	        for(int j = i;j<n;j++){
	            sum = sum + arr[j];
	            maxSum = Math.max(sum,maxSum);
	        }
	        System.out.println(maxSum);
	        
	        
	    }
	
	}
}
