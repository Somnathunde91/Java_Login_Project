package Practice_Q1;

class student 
{
	static int count = 0 ;
	student()
	{
		count++;
	}
	static void display()
	{
		System.out.println("Total Object -->>"+count);
	}
}
public class Method_08 {

	public static void main(String[] args) {
         System.out.println("Start @ Cyber Success");
         student ref1 = new student();
         student ref2 = new student();
         student ref3 = new student();
         student ref4 = new student();
         student.display();
         System.out.println("Stop @ Cyber Success");
	}

}
