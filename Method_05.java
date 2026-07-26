package Practice_Q1;
import java.util.Scanner ;
class Demo4
{
	static int isCountDigit(int num)
	{
		int count = 0 ;
		while(num > 0)
		{
			int rem = num % 10 ;
			count++;
			num = num / 10 ;
		}
		return count;
	}
}
public class Method_05 {

	public static void main(String[] args) {
		 Scanner ref = new Scanner(System.in);
         System.out.println("Start @ Cyber Success");
         System.out.println("Enter the n number of the -->>");
         int num = ref.nextInt();
         int count = Demo4.isCountDigit(num);
         System.out.println("Total Digit -->>"+count);
         System.out.println("Stop @ Cyber Success");
	}

}
