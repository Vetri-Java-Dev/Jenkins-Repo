//program to find 1st,2nd and 3rd price based on their sum

package assesment;
import java.util.Arrays;
import java.util.Scanner;

public class LuckyDraw {
	
	public static boolean isValid(int n) {
		return n<10000 && n>999;
	}

	public static int digitSum(int n) {
		int sum=0;
		
		while(n>0) {
			sum+=n%10;
			n/=10;
		}
		
		if(sum>10) {
			sum=digitSum(sum);
		}
		return sum;
	}
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("No of participants : ");
		int n=sc.nextInt();
		
		int[] tokens=new int[n];
		
		System.out.print("Token Number for "+n+" participants : ");
		for(int i=0;i<n;i++) {
			tokens[i]=sc.nextInt();
			
			while(!isValid(tokens[i])) {
				System.out.print("Enter valid token : ");
				tokens[i]=sc.nextInt();
			}
		}
		
		Arrays.sort(tokens);
		
		int count=0;
		
		for(int i=n-1;i>=0;i--) {
			int sum=digitSum(tokens[i]);
			
			if(count==3)break;
			
			if(sum==7) {
				System.out.println("First Prize is to token: "+tokens[i]);
				count++;
			}
			else if(sum==5) {
				System.out.println("Second Prize is to token: "+tokens[i]);
				count++;
			}
			else if(sum==3) {
				System.out.println("Third Prize is to token: "+tokens[i]);
				count++;
			}
		}
	}
}

/*[1234, 2345, 3456, 4567, 7891, 1000, 1200, 9999,
7777, 1224]*/
