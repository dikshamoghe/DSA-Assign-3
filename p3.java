import java.util.*;
class CrossX{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();

		int num=1;

		for(int i=1; i<=n; i++){
			if(i<3){
				for(int j=1; j<=n; j++){
					if(i==j || i+j==n+1){
						System.out.print(" "+i+" ");
					}else{
						System.out.print("   ");
					}
				}
				num++;
				System.out.println();
			}
			if(i>=3){
				for(int j=1; j<=n; j++){
					if(i==j || i+j==n+1){
						System.out.print(" "+i+" ");
					}else{
						System.out.print("   ");
					}

				}
				num--;
				System.out.println();
			}
		}

	}
}