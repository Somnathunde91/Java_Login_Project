package Practice_Q1;

public class Method_09 {

	static int acount ;
	Method_09()
	{
		acount++;	
	}
	static void Display()
	{
		System.out.println("Total Account "+acount);
	}
	public static void main(String[] args) {
       System.out.println("Account Open");
       Method_09 somnath = new Method_09();
       Method_09 sahil = new Method_09();
       Method_09 pankaj = new Method_09();
       Method_09 project = new Method_09();
       
       Display();
       System.out.println("Account close");

	}

}
