package Practice_Q1;
interface Vehicle
{
	 void start();
	 void stop();
	 void accelerate();
	 
}
class Bike implements Vehicle
{
	public void start()
	{
		System.out.println("Start Bike");
	}
    public void stop()
    {
    	System.out.println("Stop Bike");
    }
    public void accelerate()
    {
    	System.out.println("Speed Is 60 ");
    }
}
class Car implements Vehicle
{
	public void start()
	{
		System.out.println("Start Car");
	}
    public void stop()
    {
    	System.out.println("Stop Car");
    }
    public void accelerate()
    {
    	System.out.println("Speed Is 90 ");
    }
}
public class Example_21 {

	public static void main(String[] args) 
	{
		Vehicle ref1 = new Bike();
		ref1.start();
		ref1.stop();
		ref1.accelerate();
       System.out.println("--------------------------");
       Vehicle ref2 = new Car();
		ref2.start();
		ref2.stop();
		ref2.accelerate();
	}

}
