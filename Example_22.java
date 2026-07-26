package Practice_Q1;

abstract class SmartDevice 
{
	int deviceId ;
	String brand ;
	void deviceInfo(int deviceId ,String brand )
	{
		this.deviceId = deviceId ;
		this.brand = brand ;
		System.out.println("Divise Id : "+deviceId+" Brand "+brand);
		}
	abstract void powerConsumption();
	}
interface InternetEnabled
{
	void connectWifi();
	void disconnectWifi();
}
class SmartTV extends SmartDevice implements   InternetEnabled 
{
	 public  void powerConsumption() 
     {
  	   System.out.println("Power consumttion 1400V in SmartTV");
     }
	 public void connectWifi()
	 {
		 System.out.println("6 conextion from SmartTV");
	 }
	 public void disconnectWifi()
	 {
		 System.out.println("Disconection of 4 from SmartTV");
	 }
 
}
class SmartPhone extends SmartDevice implements   InternetEnabled 
{
	 public  void powerConsumption() 
     {
  	   System.out.println("Power consumttion 400V in SmartTV");
     }
	 public void connectWifi()
	 {
		 System.out.println("2 conextion from SmartTV");
	 }
	 public void disconnectWifi()
	 {
		 System.out.println("Disconection of 2 from SmartTV");
	 }
 
}
class SmartWatch extends SmartDevice implements   InternetEnabled 
{
	 public  void powerConsumption() 
     {
  	   System.out.println("Power consumttion 50V in SmartTV");
     }
	 public void connectWifi()
	 {
		 System.out.println("1 conextion from SmartTV");
	 }
	 public void disconnectWifi()
	 {
		 System.out.println("Disconection of 0 from SmartTV");
	 }
 
}
public class Example_22 {

	public static void main(String[] args)
    {
		SmartDevice ref1 = new SmartTV();
		ref1.deviceInfo(9699 , "LG");
		InternetEnabled obj1 =  new SmartTV();
		ref1.powerConsumption();
         obj1.connectWifi();
         obj1.disconnectWifi();
         System.out.println();
         System.out.println("---------------------------");
         
		SmartDevice ref2 = new SmartPhone();
		InternetEnabled obj2 =  new SmartPhone();
		ref2.powerConsumption();
        obj2.connectWifi();
        obj2.disconnectWifi();
        System.out.println();
        System.out.println("---------------------------");

		SmartDevice ref3 = new SmartWatch();
		InternetEnabled obj3 =  new SmartWatch();
		ref3.powerConsumption();
        obj3.connectWifi();
        obj3.disconnectWifi();
        System.out.println();
        System.out.println("---------------------------");
      
	}

}
