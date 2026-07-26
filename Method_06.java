


package Practice_Q1;
import java.util.Scanner ;
class Demo6
{
	static int factorial(int num)
	{
		int fact = 1 ;
	
		for(int i = 1 ;i<=num;i++)
		{
			 fact = factorial(i) * factorial(num+1);
		}
		return fact ;
	}
}
public class Method_06 {

	public static void main(String[] args) {
		 Scanner ref = new Scanner(System.in);
         System.out.println("Enter the n number of the -->>");
         int num = ref.nextInt();
         int fact = Demo6.factorial(num);
         System.out.println("Total Digit -->>"+fact);
         System.out.println("Stop @ Cyber Success");
	}

}

