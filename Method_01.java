package Practice_Q1;
import java.util.Scanner ;
class Demo 
{
	int num ;
	public void Even_Odd(int num)
	{
		this.num = num ;
		if(this.num % 2 == 0)
		{
			System.out.println("The Number Is The Even");
		}
		else
		{
			System.out.println("The Number Is The Odd");
		}
	}
}
public class Method_01 {

	public static void main(String[] args) {
      Scanner ref = new Scanner(System.in);
      Demo ref1 = new Demo();
      System.out.println("Enter the n number of the -->>");
      ref1.num = ref.nextInt();
      ref1.Even_Odd(ref1.num);
	}

}
