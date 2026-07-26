package Practice_Q1;
import java.util.Scanner ;
class operation 
{
	static int a;
	static int b;
  void add()
  {
	  System.out.println("Addition "+(a+b));
  }
  void sub()
  {
	  System.out.println("Subtraction "+(a-b));

  }
  void mul()
  {
	  System.out.println("Multiplction "+(a*b));

  }
  void div()
  {
	  System.out.println("Division "+(a/b));
  }
}
public class Method_10 {
	public static void main(String[] args) {
      System.out.println("Start Opertion");
      Scanner ref =  new Scanner(System.in);
      System.out.println("Enter A First Number ");
      operation.a = ref.nextInt();
      System.out.println("Enterr the Seconde Number ");
      operation.b = ref.nextInt();
      operation ref1 = new operation();
      ref1.add();
      ref1.sub();
      ref1.mul();
      ref1.div();
      System.out.println("Stop Operation");      
	}

}
