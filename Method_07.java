package Practice_Q1;
class som
{
	static int factorials(int num)
	{
		int fact = 1 ;
		for(int i = 1 ;i<=num;i++)
		{
			if(num==0 || num==1)
			{
				return 1 ;
				
			}
		
		}
	       return  num * factorials(num-1);

	}
}
public class Method_07 {
	public static void main(String[] args) {
		int num = 5 ;
		int fact = som.factorials(num);
		System.out.println("Factoreal "+num+"!"+" -->> "+fact);
	}
}
