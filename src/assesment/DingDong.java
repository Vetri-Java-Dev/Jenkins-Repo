//program to print range of numbers every 5th position has ding or dong
package assesment;
import java.util.Scanner;

public class DingDong {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter starting number : ");
		int lowerbound=sc.nextInt();
		
		System.out.print("Enter ending number : ");
		int upperbound=sc.nextInt();
		
		boolean isDing=true;
		int count=0;
		
		for(int i=lowerbound;i<=upperbound;i++) {
			if(count==4) {
				if(isDing) {
					System.out.print("Ding ");
					isDing=false;
					count=0;
				}
				else {
					System.out.print("Dong ");
					isDing=true;
					count=0;
				}
			}
			else {
				System.out.print(i+" ");
				count++;
			}
		}
	}
}
