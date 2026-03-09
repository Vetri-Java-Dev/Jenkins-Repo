//program to find sum of proper divisor and equal to the n or not

package assesment;
import java.util.Scanner;

public class PerfectNumber {
	public static boolean isPerfect(int n) {
		int sum=0;
		
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
		
		return sum==n;
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
	
		System.out.print("Enter a positive integer : ");
		int n=sc.nextInt();
		
		if(isPerfect(n)) {
			System.out.print("The given number is perfect");
		}
		else {
			System.out.print("The given number is not perfect");
		}
	}
}
