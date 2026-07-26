package Practice_Q1;
import java.util.Scanner ;

class Demo3
{
	static void isPalindrom(int num)
	{
		int dubblicate = num;
		int rev = 0 ;
		while(num > 0)
		{
			int rem = num % 10 ;
			rev = (rev * 10)+rem ;
			num = num / 10 ;
		}
		if(rev == dubblicate)
		{
			System.out.println("The Number Is Palindrom");
		}
		else
		{
			System.out.println("The Number Is Not Palindrom");
		}
	}
}
public class Method_04 {

	public static void main(String[] args) {
      Scanner ref = new Scanner(System.in);
      System.out.println("Enter the N number of the -->>");
      int num = ref.nextInt();
      Demo3.isPalindrom(num);
	}

}
