package Practice_Q1;

abstract class shap 
{
	shap()
	{
		System.out.println("Inside Sahp Abstraction Class ");
	}
	abstract void calculateArea();
	abstract void calculatePerimeter();
    
}
class Circle4 extends shap 
{
	public Circle4()
	{
		super();
		System.out.println("Inside Circle  Constructor -->> ");
	}
	double radius = 5 ;
	public void calculateArea()
	{
		double area = 3.14 * radius * radius ;
		System.out.println("Area of Circle -->> "+area);
	}
	public void calculatePerimeter()
	{
		double perimeter = 2 * 3.14 * radius;
		System.out.println("Area of Perimeter -->> "+perimeter);
	}
}
class Rectangle4 extends shap 
{
	double radius = 20 ;

	public Rectangle4()
	{
		super();
		System.out.println("Inside Rectangle Constructor -->> ");
	}
	public void calculateArea()
	{
		double area = 3.14 * radius * radius ;
		System.out.println("Area of Circle -->> "+area);
	}
	public void calculatePerimeter()
	{
		double perimeter = 2 * 3.14 * radius;
		System.out.println("Area of Perimeter -->> "+perimeter);
	}
}
public class Example_19 {

	public static void main(String[] args)
	{
      System.out.println("Start @ cyber success ");
      shap ref1 = new Circle4();
      ref1.calculateArea();
      ref1.calculatePerimeter();
      System.out.println("-----------------------------");
      System.out.println();
      shap ref2 = new Rectangle4();
      ref2.calculateArea();
      ref2.calculatePerimeter();
      System.out.println("Stop @ cyber success ");
	}

}
