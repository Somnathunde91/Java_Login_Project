package Practice_Q1;

public class Example_07 {

	public static void main(String[] args) {
        int n = 5 ;
        int num = 5 ;
        int num2 = 2 ;
        for(int i = 1 ; i<=n;i++)
        {
        	for(int j = 1 ; j<=n-i;j++)
        	{
        		System.out.print(" ");
        	}
        	
        	for(int j = 1  ; j <= i;j++)
        	{
        		if(i==1 || i== n+1 ||  j==1 || j==i) {
        		System.out.print(num+" ");
        		}
        		else{
        			System.out.print("  ");
        		}
        	}
        	num-- ;
        	System.out.println();
        }
        for(int i = n-1 ;i>=1;i--)
        {
        	for(int j = 1 ;j<=n-i;j++) {
        		System.out.print(" ");
        	}
        for(int j =  1;j<=i;j++)
        {
        	if(i==1 || j==1 || j==i){
        		System.out.print(num2+" ");
        		}
        		else{
        			System.out.print("  ");
        		}
        }
        num2++;
        System.out.println();
        }
	}

}
