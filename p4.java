import java.util.Scanner;
class SpiralLayer{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=2*(n-1)+1;

		for(int i=1 ;i<=m ;i++){
			for(int j=1; j<=m ; j++){
				int top=i-1;
				int bottom=m-i;
				int left=j-1;
				int right=m-j;
			
				int smallest=Math.min(Math.min(top,bottom),Math.min(left,right));
			
				int num=n-smallest;
				System.out.print(num+" ");
			}
			System.out.println();
		}
	}
}

//Output :
		3	3	3	3	3
		3	2	2	2	3
		3	2	1	2	3
		3	2	2	2	3
		3	3	3	3	3	

// TC : O(n^2)
      SC : O(1)	