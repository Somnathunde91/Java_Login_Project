
package Practice_Q1;
import java.util.Scanner;
class Demo1 
{
	int Squre(int num)
	{
		int sqr = num * num ;
		return sqr ;
	}
}
public class Method_02 {

	public static void main(String[] args) {
       Scanner ref = new Scanner(System.in);
       Demo1 d = new Demo1();
       System.out.println("Enter the N Number of the -->>");
       int num = ref.nextInt();
       int sq = d.Squre(num);
       System.out.println("The Squre Of The "+sq);
	}

}
