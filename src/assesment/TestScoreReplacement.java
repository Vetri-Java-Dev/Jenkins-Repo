//program to replace test scores based on certain criteria defined by teacher

package assesment;
import java.util.*;

public class TestScoreReplacement {
	
	public static int replacement(int n) {
		
		if(n%9==0)return 4;
		else if((n%10)==3)return 3;
		else if(n%8==0)return 2;
		else if((n&1)==1)return 1;
		else if((n&1)==0)return 0;
		
		return n;
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> list=new ArrayList<>();
		
		System.out.print("Enter the scores (enter a negative number to stop input) :");
		
		while(true) {
			int element=sc.nextInt();
			
			if(element<0)break;
			
			list.add(element);
		}
		
		int[] scores=new int[list.size()];
		
		for(int i=0;i<list.size();i++) {
			scores[i]=replacement(list.get(i));
		}
		
		System.out.print(Arrays.toString(scores));
		
		
	}
}
