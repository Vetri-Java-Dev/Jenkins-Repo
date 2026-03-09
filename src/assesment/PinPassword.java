//program to evaluate pin based on the rules

package assesment;
import java.util.Scanner;

public class PinPassword {
	
	public static int generatePin(int[] inputs) {
		
		//assigning max unit to get min
		int minUnit=9;
        int minTens=9;
        int minHundreds=9;
        
        //assigning min unit to get max
        int maxDigit=0;

        for(int num : inputs) {
            int unit=num%10;
            int tens=(num/10)%10;
            int hundreds=(num/100)% 10;

            minUnit=Math.min(minUnit,unit);
            minTens=Math.min(minTens,tens);
            minHundreds=Math.min(minHundreds,hundreds);

            maxDigit=Math.max(maxDigit,unit);
            maxDigit=Math.max(maxDigit,tens);
            maxDigit=Math.max(maxDigit,hundreds);
      
        }
        return maxDigit*1000
        		+minHundreds*100
        		+minTens*10
        		+minUnit;
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		int[] inputs=new int[3];
		for(int i=1;i<=3;i++) {
			System.out.print("Input "+i+" : ");
			inputs[i-1]=sc.nextInt();
		}
		
		System.out.print("then ,PIN = "+generatePin(inputs));
		
	}
}
