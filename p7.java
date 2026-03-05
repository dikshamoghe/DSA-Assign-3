import java.util.*;
class OneZeroNumbers{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int one=1;
		int zero =0;
		int temp=0;
		for(int i=1; i<=n; i++){
			for(int j=1; j<=n-i;j++){
				System.out.print("  ");
			}
			
			for(int j=1; j<=i; j++){
				if(i%2==0 && j%2==0){
					System.out.print("  "+one+"  ");
				}else if(i%2==1 && j%2==1){
					System.out.print("  "+one+"  ");
				}else{
					System.out.print("  "+zero+"  ");
				}
			
			}
			System.out.println();
		
		}		

		for(int i=1; i<n; i++){
			for(int j=1; j<=i; j++){
				System.out.print("  ");
			}
			
			for(int j=1; j <=n-i; j++){
				if(i%2==0 && j%2==0){
					System.out.print("  "+one+"  ");
				}else if(i%2==1 && j%2==1){
					System.out.print("  "+one+"  ");
				}else{
					System.out.print("  "+zero+"  ");
				}
				
				
			}
			System.out.println();
			
		}
		
	}
}

// Output : 
				1
			0		1
		1		0		1
	0		1		0		1
		1		0		1
			0		1
				1

// TC : O(n^2)
      SC : O(1)