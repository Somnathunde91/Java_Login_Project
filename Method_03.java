




package Practice_Q1;
import java.util.Scanner ;
class Demo2
{
	static int reversr(int num)
	{
		int rev = 0 ;
		
		
		while(num > 0)
		{
			int rem = num % 10 ;
			rev = (rev * 10 )+rem ;
			num = num / 10 ;
		}
		return rev ;
	}
}
public class Method_03 {

	public static void main(String[] args) {
         Scanner ref = new Scanner(System.in);
         System.out.println("Enter the N number of the -->>");
         int num = ref.nextInt();
        int rev =  Demo2.reversr(num);
        System.out.println("The Number Is Reverse -->>"+rev);
         
	}

}
